package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class q6a implements TextWatcher {
    public final n0a a = new n0a(this, (byte) 13);
    public final x6a b;

    public q6a(x6a x6aVar) {
        this.b = x6aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        x6a x6aVar = this.b;
        String obj = x6aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        w6a w6aVar = x6aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = w6aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        w6aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                w6aVar.r = false;
                if (w6aVar.n >= 0) {
                    ConnectionsManager.getInstance(w6aVar.a).cancelRequest(w6aVar.n, true);
                    w6aVar.n = -1;
                }
                w6aVar.f = false;
                w6aVar.d.clear();
                w6aVar.h = false;
            } else {
                w6aVar.r = true;
                w6aVar.h = false;
            }
            w6aVar.b();
        }
        qec qecVar = x6aVar.Z1;
        if (qecVar != null) {
            qecVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        n0a n0aVar = this.a;
        if (length <= 0) {
            gl.r(n0aVar);
            a();
            return;
        }
        gl.r(n0aVar);
        gl.e3(n0aVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
