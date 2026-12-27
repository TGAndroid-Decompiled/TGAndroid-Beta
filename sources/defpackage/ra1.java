package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ra1 extends ha1 {
    public final ua1 n;

    public ra1(ua1 ua1Var) {
        super(ua1Var, 3);
        this.n = ua1Var;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        la1 la1Var = (la1) pp9Var.a;
        nxa nxaVar = (nxa) la1Var.b.getChildAt(0);
        aa1 aa1Var = ((na1) this.e.get(i)).d;
        if (aa1Var == la1Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        la1Var.setTag(aa1Var);
        ua1 ua1Var = this.n;
        vh7 vh7Var = aa1Var.f;
        if (vh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = mfe.h(ua1Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = aa1Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = aa1Var.b;
            String F = hk4.F(aa1Var.a);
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
            document2.size = aa1Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (aa1Var.e == null) {
                p16 p16Var = new p16();
                aa1Var.e = p16Var;
                p16Var.b = true;
                Utilities.e.b(new fy0(ua1Var, aa1Var, tL_documentAttributeAudio, (byte) 10));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = aa1Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            vh7 vh7Var2 = new vh7(ua1Var.e.getCurrentAccount(), tL_message, false, false);
            aa1Var.f = vh7Var2;
            vh7Var2.z0 = true;
            vh7Var = vh7Var2;
        }
        nxaVar.f(vh7Var, z2);
        boolean z3 = aa1Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            nxaVar.k0 = f;
        }
        if (nxaVar.j0 != z4) {
            nxaVar.j0 = z4;
            nxaVar.invalidate();
        }
        la1Var.d = z2;
        la1Var.c.setText(an.j0(aa1Var.c, false, false));
        la1Var.a.a(this.n.h.j.contains(aa1Var), z);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        la1 la1Var = new la1(this, viewGroup.getContext(), (byte) 1);
        la1Var.e = (byte) 3;
        qa1 qa1Var = new qa1(this, viewGroup.getContext(), la1Var);
        qa1Var.setCheckForButtonPress(true);
        la1Var.b.addView(qa1Var);
        return new pp9(la1Var);
    }
}
