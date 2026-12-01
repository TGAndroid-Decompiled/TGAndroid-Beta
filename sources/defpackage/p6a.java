package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class p6a implements TextWatcher {
    public final w0a a = new w0a(this, (byte) 11);
    public final w6a b;

    public p6a(w6a w6aVar) {
        this.b = w6aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        w6a w6aVar = this.b;
        String obj = w6aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        v6a v6aVar = w6aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = v6aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        v6aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                v6aVar.r = false;
                if (v6aVar.n >= 0) {
                    ConnectionsManager.getInstance(v6aVar.a).cancelRequest(v6aVar.n, true);
                    v6aVar.n = -1;
                }
                v6aVar.f = false;
                v6aVar.d.clear();
                v6aVar.h = false;
            } else {
                v6aVar.r = true;
                v6aVar.h = false;
            }
            v6aVar.b();
        }
        oec oecVar = w6aVar.Z1;
        if (oecVar != null) {
            oecVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        w0a w0aVar = this.a;
        if (length <= 0) {
            gl.r(w0aVar);
            a();
            return;
        }
        gl.r(w0aVar);
        gl.e3(w0aVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
