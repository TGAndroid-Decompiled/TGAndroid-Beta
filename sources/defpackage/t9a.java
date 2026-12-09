package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class t9a implements TextWatcher {
    public final ku9 a = new ku9(this, (byte) 23);
    public final aaa b;

    public t9a(aaa aaaVar) {
        this.b = aaaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        aaa aaaVar = this.b;
        String obj = aaaVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        z9a z9aVar = aaaVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = z9aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        z9aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                z9aVar.r = false;
                if (z9aVar.n >= 0) {
                    ConnectionsManager.getInstance(z9aVar.a).cancelRequest(z9aVar.n, true);
                    z9aVar.n = -1;
                }
                z9aVar.f = false;
                z9aVar.d.clear();
                z9aVar.h = false;
            } else {
                z9aVar.r = true;
                z9aVar.h = false;
            }
            z9aVar.b();
        }
        bic bicVar = aaaVar.Z1;
        if (bicVar != null) {
            bicVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        ku9 ku9Var = this.a;
        if (length <= 0) {
            bm.r(ku9Var);
            a();
            return;
        }
        bm.r(ku9Var);
        bm.g3(ku9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
