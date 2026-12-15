package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class g91 extends v81 {
    public final j91 n;

    public g91(j91 j91Var) {
        super(j91Var, 3);
        this.n = j91Var;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        a91 a91Var = (a91) fh9Var.a;
        foa foaVar = (foa) a91Var.b.getChildAt(0);
        o81 o81Var = ((c91) this.e.get(i)).d;
        if (o81Var == a91Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        a91Var.setTag(o81Var);
        j91 j91Var = this.n;
        bb7 bb7Var = o81Var.f;
        if (bb7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = glc.h(j91Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = o81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = o81Var.b;
            String E = xf4.E(o81Var.a);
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
            document2.size = o81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (o81Var.e == null) {
                tv5 tv5Var = new tv5();
                o81Var.e = tv5Var;
                tv5Var.b = true;
                Utilities.e.b(new xw0(j91Var, o81Var, tL_documentAttributeAudio, (byte) 10));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = o81Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            bb7 bb7Var2 = new bb7(j91Var.e.getCurrentAccount(), tL_message, false, false);
            o81Var.f = bb7Var2;
            bb7Var2.z0 = true;
            bb7Var = bb7Var2;
        }
        foaVar.f(bb7Var, z2);
        boolean z3 = o81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            foaVar.h0 = f;
        }
        if (foaVar.g0 != z4) {
            foaVar.g0 = z4;
            foaVar.invalidate();
        }
        a91Var.d = z2;
        a91Var.c.setText(bm.j0(o81Var.c, false, false));
        a91Var.a.a(this.n.h.j.contains(o81Var), z);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        a91 a91Var = new a91(this, viewGroup.getContext(), (byte) 1);
        a91Var.e = (byte) 3;
        f91 f91Var = new f91(this, viewGroup.getContext(), a91Var);
        f91Var.setCheckForButtonPress(true);
        a91Var.b.addView(f91Var);
        return new fh9(a91Var);
    }
}
