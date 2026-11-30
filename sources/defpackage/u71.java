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
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        o71 o71Var = (o71) na9Var.a;
        iha ihaVar = (iha) o71Var.b.getChildAt(0);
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
        y57 y57Var = d71Var.f;
        if (y57Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = pdc.h(x71Var.e.getCurrentAccount()).e();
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
            String E = tc4.E(d71Var.a);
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
                iq5 iq5Var = new iq5();
                d71Var.e = iq5Var;
                iq5Var.b = true;
                Utilities.e.c(new tu0(x71Var, d71Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = d71Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            y57 y57Var2 = new y57(x71Var.e.getCurrentAccount(), tL_message, false, false);
            d71Var.f = y57Var2;
            y57Var2.z0 = true;
            y57Var = y57Var2;
        }
        ihaVar.f(y57Var, z2);
        boolean z3 = d71Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ihaVar.h0 = f;
        }
        if (ihaVar.g0 != z4) {
            ihaVar.g0 = z4;
            ihaVar.invalidate();
        }
        o71Var.d = z2;
        o71Var.c.setText(gl.j0(d71Var.c, false, false));
        o71Var.a.a(this.n.h.j.contains(d71Var), z);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        o71 o71Var = new o71(this, viewGroup.getContext(), (byte) 1);
        o71Var.e = (byte) 3;
        t71 t71Var = new t71(this, viewGroup.getContext(), o71Var);
        t71Var.setCheckForButtonPress(true);
        o71Var.b.addView(t71Var);
        return new na9(o71Var);
    }
}
