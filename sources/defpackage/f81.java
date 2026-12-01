package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class f81 extends v71 {
    public final i81 n;

    public f81(i81 i81Var) {
        super(i81Var, 3);
        this.n = i81Var;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        z71 z71Var = (z71) yc9Var.a;
        tja tjaVar = (tja) z71Var.b.getChildAt(0);
        o71 o71Var = ((b81) this.e.get(i)).d;
        if (o71Var == z71Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        z71Var.setTag(o71Var);
        i81 i81Var = this.n;
        a87 a87Var = o71Var.f;
        if (a87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = bgc.h(i81Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = o71Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = o71Var.b;
            String E = vd4.E(o71Var.a);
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
            document2.size = o71Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (o71Var.e == null) {
                js5 js5Var = new js5();
                o71Var.e = js5Var;
                js5Var.b = true;
                Utilities.e.c(new fv0(i81Var, o71Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = o71Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            a87 a87Var2 = new a87(i81Var.e.getCurrentAccount(), tL_message, false, false);
            o71Var.f = a87Var2;
            a87Var2.z0 = true;
            a87Var = a87Var2;
        }
        tjaVar.f(a87Var, z2);
        boolean z3 = o71Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            tjaVar.h0 = f;
        }
        if (tjaVar.g0 != z4) {
            tjaVar.g0 = z4;
            tjaVar.invalidate();
        }
        z71Var.d = z2;
        z71Var.c.setText(gl.j0(o71Var.c, false, false));
        z71Var.a.a(this.n.h.j.contains(o71Var), z);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        z71 z71Var = new z71(this, viewGroup.getContext(), (byte) 1);
        z71Var.e = (byte) 3;
        e81 e81Var = new e81(this, viewGroup.getContext(), z71Var);
        e81Var.setCheckForButtonPress(true);
        z71Var.b.addView(e81Var);
        return new yc9(z71Var);
    }
}
