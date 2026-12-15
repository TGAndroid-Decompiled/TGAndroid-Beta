package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class taa implements TextWatcher {
    public final iv9 a = new iv9(this, (byte) 24);
    public final aba b;

    public taa(aba abaVar) {
        this.b = abaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        aba abaVar = this.b;
        String obj = abaVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        zaa zaaVar = abaVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = zaaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        zaaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                zaaVar.r = false;
                if (zaaVar.n >= 0) {
                    ConnectionsManager.getInstance(zaaVar.a).cancelRequest(zaaVar.n, true);
                    zaaVar.n = -1;
                }
                zaaVar.f = false;
                zaaVar.d.clear();
                zaaVar.h = false;
            } else {
                zaaVar.r = true;
                zaaVar.h = false;
            }
            zaaVar.b();
        }
        rjc rjcVar = abaVar.Z1;
        if (rjcVar != null) {
            rjcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        iv9 iv9Var = this.a;
        if (length <= 0) {
            bm.r(iv9Var);
            a();
            return;
        }
        bm.r(iv9Var);
        bm.g3(iv9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
