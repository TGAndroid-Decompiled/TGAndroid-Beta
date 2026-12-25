package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class fja implements TextWatcher {
    public final kia a = new kia(this, (byte) 2);
    public final mja b;

    public fja(mja mjaVar) {
        this.b = mjaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        mja mjaVar = this.b;
        String obj = mjaVar.W1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        lja ljaVar = mjaVar.a2;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = ljaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        ljaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                ljaVar.r = false;
                if (ljaVar.n >= 0) {
                    ConnectionsManager.getInstance(ljaVar.a).cancelRequest(ljaVar.n, true);
                    ljaVar.n = -1;
                }
                ljaVar.f = false;
                ljaVar.d.clear();
                ljaVar.h = false;
            } else {
                ljaVar.r = true;
                ljaVar.h = false;
            }
            ljaVar.b();
        }
        jtc jtcVar = mjaVar.c2;
        if (jtcVar != null) {
            jtcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        kia kiaVar = this.a;
        if (length <= 0) {
            cn.r(kiaVar);
            a();
            return;
        }
        cn.r(kiaVar);
        cn.h3(kiaVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
