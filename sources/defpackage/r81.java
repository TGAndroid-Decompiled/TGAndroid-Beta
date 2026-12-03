package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class r81 extends h81 {
    public final u81 n;

    public r81(u81 u81Var) {
        super(u81Var, 3);
        this.n = u81Var;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        l81 l81Var = (l81) od9Var.a;
        jka jkaVar = (jka) l81Var.b.getChildAt(0);
        a81 a81Var = ((n81) this.e.get(i)).d;
        if (a81Var == l81Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        l81Var.setTag(a81Var);
        u81 u81Var = this.n;
        s87 s87Var = a81Var.f;
        if (s87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = xgc.h(u81Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = a81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = a81Var.b;
            String E = pe4.E(a81Var.a);
            TLRPC.Document document = tL_message.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = tL_message.date;
            if (E.length() <= 0) {
                E = "mp3";
            }
            document.mime_type = "audio/".concat(E);
            TLRPC.Document document2 = tL_message.media.document;
            document2.size = a81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (a81Var.e == null) {
                ct5 ct5Var = new ct5();
                a81Var.e = ct5Var;
                ct5Var.b = true;
                Utilities.e.c(new rv0(u81Var, a81Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = a81Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            s87 s87Var2 = new s87(u81Var.e.getCurrentAccount(), tL_message, false, false);
            a81Var.f = s87Var2;
            s87Var2.z0 = true;
            s87Var = s87Var2;
        }
        jkaVar.f(s87Var, z2);
        boolean z3 = a81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            jkaVar.h0 = f;
        }
        if (jkaVar.g0 != z4) {
            jkaVar.g0 = z4;
            jkaVar.invalidate();
        }
        l81Var.d = z2;
        l81Var.c.setText(ol.j0(a81Var.c, false, false));
        l81Var.a.a(this.n.h.j.contains(a81Var), z);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        l81 l81Var = new l81(this, viewGroup.getContext(), (byte) 1);
        l81Var.e = (byte) 3;
        q81 q81Var = new q81(this, viewGroup.getContext(), l81Var);
        q81Var.setCheckForButtonPress(true);
        l81Var.b.addView(q81Var);
        return new od9(l81Var);
    }
}
