package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n91 extends d91 {
    public final q91 n;

    public n91(q91 q91Var) {
        super(q91Var, 3);
        this.n = q91Var;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        h91 h91Var = (h91) ci9Var.a;
        yoa yoaVar = (yoa) h91Var.b.getChildAt(0);
        w81 w81Var = ((j91) this.e.get(i)).d;
        if (w81Var == h91Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        h91Var.setTag(w81Var);
        q91 q91Var = this.n;
        dc7 dc7Var = w81Var.f;
        if (dc7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLObject();
            ?? tLObject = new TLObject();
            tL_message.from_id = tLObject;
            ukc ukcVar = tL_message.peer_id;
            long e = t9f.h(q91Var.e.getCurrentAccount()).e();
            tLObject.user_id = e;
            ukcVar.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = w81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = w81Var.b;
            String F = pg4.F(w81Var.a);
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
            document2.size = w81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (w81Var.e == null) {
                bw5 bw5Var = new bw5();
                w81Var.e = bw5Var;
                bw5Var.b = true;
                Utilities.e.b(new kw0(q91Var, w81Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            ?? tLObject2 = new TLObject();
            tLObject2.file_name = w81Var.a.getName();
            tL_message.media.document.attributes.add(tLObject2);
            dc7 dc7Var2 = new dc7(q91Var.e.getCurrentAccount(), tL_message, false, false);
            w81Var.f = dc7Var2;
            dc7Var2.z0 = true;
            dc7Var = dc7Var2;
        }
        yoaVar.f(dc7Var, z2);
        boolean z3 = w81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            yoaVar.k0 = f;
        }
        if (yoaVar.j0 != z4) {
            yoaVar.j0 = z4;
            yoaVar.invalidate();
        }
        h91Var.d = z2;
        h91Var.c.setText(nm.j0(w81Var.c, false, false));
        h91Var.a.a(this.n.h.j.contains(w81Var), z);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        h91 h91Var = new h91(this, viewGroup.getContext(), (byte) 1);
        h91Var.e = (byte) 3;
        m91 m91Var = new m91(this, viewGroup.getContext(), h91Var);
        m91Var.setCheckForButtonPress(true);
        h91Var.b.addView(m91Var);
        return new ci9(h91Var);
    }
}
