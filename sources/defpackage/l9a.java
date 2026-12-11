package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class l9a implements TextWatcher {
    public final mw9 a = new mw9(this, (byte) 21);
    public final s9a b;

    public l9a(s9a s9aVar) {
        this.b = s9aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        s9a s9aVar = this.b;
        String obj = s9aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        r9a r9aVar = s9aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = r9aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        r9aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                r9aVar.r = false;
                if (r9aVar.n >= 0) {
                    ConnectionsManager.getInstance(r9aVar.a).cancelRequest(r9aVar.n, true);
                    r9aVar.n = -1;
                }
                r9aVar.f = false;
                r9aVar.d.clear();
                r9aVar.h = false;
            } else {
                r9aVar.r = true;
                r9aVar.h = false;
            }
            r9aVar.b();
        }
        rhc rhcVar = s9aVar.Z1;
        if (rhcVar != null) {
            rhcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        mw9 mw9Var = this.a;
        if (length <= 0) {
            am.r(mw9Var);
            a();
            return;
        }
        am.r(mw9Var);
        am.g3(mw9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
