package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class rca implements TextWatcher {
    public final gx9 a = new gx9(this, (byte) 23);
    public final yca b;

    public rca(yca ycaVar) {
        this.b = ycaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        yca ycaVar = this.b;
        String obj = ycaVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        xca xcaVar = ycaVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = xcaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        xcaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                xcaVar.r = false;
                if (xcaVar.n >= 0) {
                    ConnectionsManager.getInstance(xcaVar.a).cancelRequest(xcaVar.n, true);
                    xcaVar.n = -1;
                }
                xcaVar.f = false;
                xcaVar.d.clear();
                xcaVar.h = false;
            } else {
                xcaVar.r = true;
                xcaVar.h = false;
            }
            xcaVar.b();
        }
        jmc jmcVar = ycaVar.Z1;
        if (jmcVar != null) {
            jmcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        gx9 gx9Var = this.a;
        if (length <= 0) {
            bm.r(gx9Var);
            a();
            return;
        }
        bm.r(gx9Var);
        bm.h3(gx9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
