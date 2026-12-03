package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class f7a implements TextWatcher {
    public final e1a a = new e1a(this, (byte) 12);
    public final m7a b;

    public f7a(m7a m7aVar) {
        this.b = m7aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        m7a m7aVar = this.b;
        String obj = m7aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        l7a l7aVar = m7aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = l7aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        l7aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                l7aVar.r = false;
                if (l7aVar.n >= 0) {
                    ConnectionsManager.getInstance(l7aVar.a).cancelRequest(l7aVar.n, true);
                    l7aVar.n = -1;
                }
                l7aVar.f = false;
                l7aVar.d.clear();
                l7aVar.h = false;
            } else {
                l7aVar.r = true;
                l7aVar.h = false;
            }
            l7aVar.b();
        }
        kfc kfcVar = m7aVar.Z1;
        if (kfcVar != null) {
            kfcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        e1a e1aVar = this.a;
        if (length <= 0) {
            ol.r(e1aVar);
            a();
            return;
        }
        ol.r(e1aVar);
        ol.e3(e1aVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
