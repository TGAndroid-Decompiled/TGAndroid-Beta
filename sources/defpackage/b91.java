package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b91 extends r81 {
    public final e91 n;

    public b91(e91 e91Var) {
        super(e91Var, 3);
        this.n = e91Var;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        v81 v81Var = (v81) rc9Var.a;
        mia miaVar = (mia) v81Var.b.getChildAt(0);
        k81 k81Var = ((x81) this.e.get(i)).d;
        if (k81Var == v81Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        v81Var.setTag(k81Var);
        e91 e91Var = this.n;
        z77 z77Var = k81Var.f;
        if (z77Var == null) {
            fac facVar = new fac();
            facVar.out = true;
            facVar.id = i;
            facVar.peer_id = new TLObject();
            ?? tLObject = new TLObject();
            facVar.from_id = tLObject;
            bnc bncVar = facVar.peer_id;
            long e = zhf.h(e91Var.e.getCurrentAccount()).e();
            tLObject.user_id = e;
            bncVar.user_id = e;
            facVar.date = (int) (System.currentTimeMillis() / 1000);
            facVar.message = "";
            facVar.attachPath = k81Var.a.getPath();
            mfc mfcVar = new mfc();
            facVar.media = mfcVar;
            mfcVar.flags |= 3;
            mfcVar.document = new TLRPC.TL_document();
            facVar.flags |= 768;
            facVar.dialog_id = k81Var.b;
            String F = le4.F(k81Var.a);
            TLRPC.Document document = facVar.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = facVar.date;
            if (F.length() <= 0) {
                F = "mp3";
            }
            document.mime_type = "audio/".concat(F);
            TLRPC.Document document2 = facVar.media.document;
            document2.size = k81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (k81Var.e == null) {
                rs5 rs5Var = new rs5();
                k81Var.e = rs5Var;
                rs5Var.b = true;
                Utilities.e.b(new zv0(e91Var, k81Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            facVar.media.document.attributes.add(tL_documentAttributeAudio);
            ?? tLObject2 = new TLObject();
            tLObject2.file_name = k81Var.a.getName();
            facVar.media.document.attributes.add(tLObject2);
            z77 z77Var2 = new z77(e91Var.e.getCurrentAccount(), facVar, false, false);
            k81Var.f = z77Var2;
            z77Var2.z0 = true;
            z77Var = z77Var2;
        }
        miaVar.f(z77Var, z2);
        boolean z3 = k81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            miaVar.k0 = f;
        }
        if (miaVar.j0 != z4) {
            miaVar.j0 = z4;
            miaVar.invalidate();
        }
        v81Var.d = z2;
        v81Var.c.setText(pm.j0(k81Var.c, false, false));
        v81Var.a.a(this.n.h.j.contains(k81Var), z);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        v81 v81Var = new v81(this, viewGroup.getContext(), (byte) 1);
        v81Var.e = (byte) 3;
        a91 a91Var = new a91(this, viewGroup.getContext(), v81Var);
        a91Var.setCheckForButtonPress(true);
        v81Var.b.addView(a91Var);
        return new rc9(v81Var);
    }
}
