package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class m6a implements TextWatcher {
    public final j0a a = new j0a(this, (byte) 13);
    public final t6a b;

    public m6a(t6a t6aVar) {
        this.b = t6aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        t6a t6aVar = this.b;
        String obj = t6aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        s6a s6aVar = t6aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = s6aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        s6aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                s6aVar.r = false;
                if (s6aVar.n >= 0) {
                    ConnectionsManager.getInstance(s6aVar.a).cancelRequest(s6aVar.n, true);
                    s6aVar.n = -1;
                }
                s6aVar.f = false;
                s6aVar.d.clear();
                s6aVar.h = false;
            } else {
                s6aVar.r = true;
                s6aVar.h = false;
            }
            s6aVar.b();
        }
        lec lecVar = t6aVar.Z1;
        if (lecVar != null) {
            lecVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        j0a j0aVar = this.a;
        if (length <= 0) {
            gl.r(j0aVar);
            a();
            return;
        }
        gl.r(j0aVar);
        gl.e3(j0aVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
