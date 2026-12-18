package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class pia implements TextWatcher {
    public final w0a a = new w0a(this, (byte) 26);
    public final wia b;

    public pia(wia wiaVar) {
        this.b = wiaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        wia wiaVar = this.b;
        String obj = wiaVar.W1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        via viaVar = wiaVar.a2;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = viaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        viaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                viaVar.r = false;
                if (viaVar.n >= 0) {
                    ConnectionsManager.getInstance(viaVar.a).cancelRequest(viaVar.n, true);
                    viaVar.n = -1;
                }
                viaVar.f = false;
                viaVar.d.clear();
                viaVar.h = false;
            } else {
                viaVar.r = true;
                viaVar.h = false;
            }
            viaVar.b();
        }
        ksc kscVar = wiaVar.c2;
        if (kscVar != null) {
            kscVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        w0a w0aVar = this.a;
        if (length <= 0) {
            cm.r(w0aVar);
            a();
            return;
        }
        cm.r(w0aVar);
        cm.g3(w0aVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
