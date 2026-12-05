package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class n8a implements TextWatcher {
    public final ax9 a = new ax9(this, (byte) 17);
    public final u8a b;

    public n8a(u8a u8aVar) {
        this.b = u8aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        u8a u8aVar = this.b;
        String obj = u8aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        t8a t8aVar = u8aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = t8aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        t8aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                t8aVar.r = false;
                if (t8aVar.n >= 0) {
                    ConnectionsManager.getInstance(t8aVar.a).cancelRequest(t8aVar.n, true);
                    t8aVar.n = -1;
                }
                t8aVar.f = false;
                t8aVar.d.clear();
                t8aVar.h = false;
            } else {
                t8aVar.r = true;
                t8aVar.h = false;
            }
            t8aVar.b();
        }
        ahc ahcVar = u8aVar.Z1;
        if (ahcVar != null) {
            ahcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        ax9 ax9Var = this.a;
        if (length <= 0) {
            pl.r(ax9Var);
            a();
            return;
        }
        pl.r(ax9Var);
        pl.f3(ax9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
