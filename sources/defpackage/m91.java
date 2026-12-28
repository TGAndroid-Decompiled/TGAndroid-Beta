package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m91 extends c91 {
    public final p91 n;

    public m91(p91 p91Var) {
        super(p91Var, 3);
        this.n = p91Var;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        g91 g91Var = (g91) kg9Var.a;
        dna dnaVar = (dna) g91Var.b.getChildAt(0);
        v81 v81Var = ((i91) this.e.get(i)).d;
        if (v81Var == g91Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        g91Var.setTag(v81Var);
        p91 p91Var = this.n;
        xa7 xa7Var = v81Var.f;
        if (xa7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLObject();
            ?? tLObject = new TLObject();
            tL_message.from_id = tLObject;
            cic cicVar = tL_message.peer_id;
            long e = b6f.h(p91Var.e.getCurrentAccount()).e();
            tLObject.user_id = e;
            cicVar.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = v81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = v81Var.b;
            String F = og4.F(v81Var.a);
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
            document2.size = v81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (v81Var.e == null) {
                zv5 zv5Var = new zv5();
                v81Var.e = zv5Var;
                zv5Var.b = true;
                Utilities.e.b(new fx0(p91Var, v81Var, tL_documentAttributeAudio, (byte) 10));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = v81Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            xa7 xa7Var2 = new xa7(p91Var.e.getCurrentAccount(), tL_message, false, false);
            v81Var.f = xa7Var2;
            xa7Var2.z0 = true;
            xa7Var = xa7Var2;
        }
        dnaVar.f(xa7Var, z2);
        boolean z3 = v81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            dnaVar.k0 = f;
        }
        if (dnaVar.j0 != z4) {
            dnaVar.j0 = z4;
            dnaVar.invalidate();
        }
        g91Var.d = z2;
        g91Var.c.setText(nm.j0(v81Var.c, false, false));
        g91Var.a.a(this.n.h.j.contains(v81Var), z);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        g91 g91Var = new g91(this, viewGroup.getContext(), (byte) 1);
        g91Var.e = (byte) 3;
        l91 l91Var = new l91(this, viewGroup.getContext(), g91Var);
        l91Var.setCheckForButtonPress(true);
        g91Var.b.addView(l91Var);
        return new kg9(g91Var);
    }
}
