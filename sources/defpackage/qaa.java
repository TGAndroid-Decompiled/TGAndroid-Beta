package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class qaa implements TextWatcher {
    public final fv9 a = new fv9(this, (byte) 24);
    public final xaa b;

    public qaa(xaa xaaVar) {
        this.b = xaaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        xaa xaaVar = this.b;
        String obj = xaaVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        waa waaVar = xaaVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = waaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        waaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                waaVar.r = false;
                if (waaVar.n >= 0) {
                    ConnectionsManager.getInstance(waaVar.a).cancelRequest(waaVar.n, true);
                    waaVar.n = -1;
                }
                waaVar.f = false;
                waaVar.d.clear();
                waaVar.h = false;
            } else {
                waaVar.r = true;
                waaVar.h = false;
            }
            waaVar.b();
        }
        kjc kjcVar = xaaVar.Z1;
        if (kjcVar != null) {
            kjcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        fv9 fv9Var = this.a;
        if (length <= 0) {
            bm.r(fv9Var);
            a();
            return;
        }
        bm.r(fv9Var);
        bm.g3(fv9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
