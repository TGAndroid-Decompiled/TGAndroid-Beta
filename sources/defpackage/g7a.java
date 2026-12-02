package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class g7a implements TextWatcher {
    public final f1a a = new f1a(this, (byte) 12);
    public final n7a b;

    public g7a(n7a n7aVar) {
        this.b = n7aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        n7a n7aVar = this.b;
        String obj = n7aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        m7a m7aVar = n7aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = m7aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        m7aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                m7aVar.r = false;
                if (m7aVar.n >= 0) {
                    ConnectionsManager.getInstance(m7aVar.a).cancelRequest(m7aVar.n, true);
                    m7aVar.n = -1;
                }
                m7aVar.f = false;
                m7aVar.d.clear();
                m7aVar.h = false;
            } else {
                m7aVar.r = true;
                m7aVar.h = false;
            }
            m7aVar.b();
        }
        lfc lfcVar = n7aVar.Z1;
        if (lfcVar != null) {
            lfcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        f1a f1aVar = this.a;
        if (length <= 0) {
            ol.r(f1aVar);
            a();
            return;
        }
        ol.r(f1aVar);
        ol.e3(f1aVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
