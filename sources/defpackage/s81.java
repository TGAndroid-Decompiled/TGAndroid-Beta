package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class s81 extends i81 {
    public final v81 n;

    public s81(v81 v81Var) {
        super(v81Var, 3);
        this.n = v81Var;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        m81 m81Var = (m81) pd9Var.a;
        kka kkaVar = (kka) m81Var.b.getChildAt(0);
        b81 b81Var = ((o81) this.e.get(i)).d;
        if (b81Var == m81Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        m81Var.setTag(b81Var);
        v81 v81Var = this.n;
        u87 u87Var = b81Var.f;
        if (u87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = ygc.h(v81Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = b81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = b81Var.b;
            String E = qe4.E(b81Var.a);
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
            document2.size = b81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (b81Var.e == null) {
                et5 et5Var = new et5();
                b81Var.e = et5Var;
                et5Var.b = true;
                Utilities.e.b(new sv0(v81Var, b81Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = b81Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            u87 u87Var2 = new u87(v81Var.e.getCurrentAccount(), tL_message, false, false);
            b81Var.f = u87Var2;
            u87Var2.z0 = true;
            u87Var = u87Var2;
        }
        kkaVar.f(u87Var, z2);
        boolean z3 = b81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            kkaVar.h0 = f;
        }
        if (kkaVar.g0 != z4) {
            kkaVar.g0 = z4;
            kkaVar.invalidate();
        }
        m81Var.d = z2;
        m81Var.c.setText(pl.j0(b81Var.c, false, false));
        m81Var.a.a(this.n.h.j.contains(b81Var), z);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        m81 m81Var = new m81(this, viewGroup.getContext(), (byte) 1);
        m81Var.e = (byte) 3;
        r81 r81Var = new r81(this, viewGroup.getContext(), m81Var);
        r81Var.setCheckForButtonPress(true);
        m81Var.b.addView(r81Var);
        return new pd9(m81Var);
    }
}
