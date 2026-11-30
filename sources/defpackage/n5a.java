package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class n5a implements TextWatcher {
    public final q0a a = new q0a(this, (byte) 9);
    public final u5a b;

    public n5a(u5a u5aVar) {
        this.b = u5aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        u5a u5aVar = this.b;
        String obj = u5aVar.X1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        t5a t5aVar = u5aVar.b2;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = t5aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        t5aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                t5aVar.r = false;
                if (t5aVar.n >= 0) {
                    ConnectionsManager.getInstance(t5aVar.a).cancelRequest(t5aVar.n, true);
                    t5aVar.n = -1;
                }
                t5aVar.f = false;
                t5aVar.d.clear();
                t5aVar.h = false;
            } else {
                t5aVar.r = true;
                t5aVar.h = false;
            }
            t5aVar.b();
        }
        jdc jdcVar = u5aVar.d2;
        if (jdcVar != null) {
            jdcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        q0a q0aVar = this.a;
        if (length <= 0) {
            hl.r(q0aVar);
            a();
            return;
        }
        hl.r(q0aVar);
        hl.e3(q0aVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
