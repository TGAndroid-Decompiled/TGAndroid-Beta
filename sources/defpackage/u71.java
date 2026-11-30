package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class u71 extends k71 {
    public final x71 n;

    public u71(x71 x71Var) {
        super(x71Var, 3);
        this.n = x71Var;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        o71 o71Var = (o71) ub9Var.a;
        oia oiaVar = (oia) o71Var.b.getChildAt(0);
        d71 d71Var = ((q71) this.e.get(i)).d;
        if (d71Var == o71Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        o71Var.setTag(d71Var);
        x71 x71Var = this.n;
        a77 a77Var = d71Var.f;
        if (a77Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = wec.h(x71Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = d71Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = d71Var.b;
            String E = zc4.E(d71Var.a);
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
            document2.size = d71Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (d71Var.e == null) {
                mr5 mr5Var = new mr5();
                d71Var.e = mr5Var;
                mr5Var.b = true;
                Utilities.e.c(new tu0(x71Var, d71Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = d71Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            a77 a77Var2 = new a77(x71Var.e.getCurrentAccount(), tL_message, false, false);
            d71Var.f = a77Var2;
            a77Var2.z0 = true;
            a77Var = a77Var2;
        }
        oiaVar.f(a77Var, z2);
        boolean z3 = d71Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            oiaVar.h0 = f;
        }
        if (oiaVar.g0 != z4) {
            oiaVar.g0 = z4;
            oiaVar.invalidate();
        }
        o71Var.d = z2;
        o71Var.c.setText(hl.j0(d71Var.c, false, false));
        o71Var.a.a(this.n.h.j.contains(d71Var), z);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        o71 o71Var = new o71(this, viewGroup.getContext(), (byte) 1);
        o71Var.e = (byte) 3;
        t71 t71Var = new t71(this, viewGroup.getContext(), o71Var);
        t71Var.setCheckForButtonPress(true);
        o71Var.b.addView(t71Var);
        return new ub9(o71Var);
    }
}
