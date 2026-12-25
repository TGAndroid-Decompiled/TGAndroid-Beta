package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class va1 extends la1 {
    public final ya1 n;

    public va1(ya1 ya1Var) {
        super(ya1Var, 3);
        this.n = ya1Var;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        pa1 pa1Var = (pa1) vo9Var.a;
        vwa vwaVar = (vwa) pa1Var.b.getChildAt(0);
        ea1 ea1Var = ((ra1) this.e.get(i)).d;
        if (ea1Var == pa1Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        pa1Var.setTag(ea1Var);
        ya1 ya1Var = this.n;
        qh7 qh7Var = ea1Var.f;
        if (qh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = yuc.h(ya1Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = ea1Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = ea1Var.b;
            String F = mk4.F(ea1Var.a);
            TLRPC.Document document = tL_message.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = tL_message.date;
            if (F.length() <= 0) {
                F = "mp3";
            }
            document.mime_type = "audio/".concat(F);
            TLRPC.Document document2 = tL_message.media.document;
            document2.size = ea1Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (ea1Var.e == null) {
                t16 t16Var = new t16();
                ea1Var.e = t16Var;
                t16Var.b = true;
                Utilities.e.b(new jy0(ya1Var, ea1Var, tL_documentAttributeAudio, (byte) 10));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = ea1Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            qh7 qh7Var2 = new qh7(ya1Var.e.getCurrentAccount(), tL_message, false, false);
            ea1Var.f = qh7Var2;
            qh7Var2.z0 = true;
            qh7Var = qh7Var2;
        }
        vwaVar.f(qh7Var, z2);
        boolean z3 = ea1Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            vwaVar.k0 = f;
        }
        if (vwaVar.j0 != z4) {
            vwaVar.j0 = z4;
            vwaVar.invalidate();
        }
        pa1Var.d = z2;
        pa1Var.c.setText(cn.j0(ea1Var.c, false, false));
        pa1Var.a.a(this.n.h.j.contains(ea1Var), z);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        pa1 pa1Var = new pa1(this, viewGroup.getContext(), (byte) 1);
        pa1Var.e = (byte) 3;
        ua1 ua1Var = new ua1(this, viewGroup.getContext(), pa1Var);
        ua1Var.setCheckForButtonPress(true);
        pa1Var.b.addView(ua1Var);
        return new vo9(pa1Var);
    }
}
