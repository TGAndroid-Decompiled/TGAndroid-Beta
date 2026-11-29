package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class n4a implements TextWatcher {
    public final xy9 a = new xy9(this, (byte) 10);
    public final u4a b;

    public n4a(u4a u4aVar) {
        this.b = u4aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        u4a u4aVar = this.b;
        String obj = u4aVar.X1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        t4a t4aVar = u4aVar.b2;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = t4aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        t4aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                t4aVar.r = false;
                if (t4aVar.n >= 0) {
                    ConnectionsManager.getInstance(t4aVar.a).cancelRequest(t4aVar.n, true);
                    t4aVar.n = -1;
                }
                t4aVar.f = false;
                t4aVar.d.clear();
                t4aVar.h = false;
            } else {
                t4aVar.r = true;
                t4aVar.h = false;
            }
            t4aVar.b();
        }
        ncc nccVar = u4aVar.d2;
        if (nccVar != null) {
            nccVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        xy9 xy9Var = this.a;
        if (length <= 0) {
            hm.r(xy9Var);
            a();
            return;
        }
        hm.r(xy9Var);
        hm.d3(xy9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
