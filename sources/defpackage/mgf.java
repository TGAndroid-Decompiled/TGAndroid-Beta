package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class mgf extends e {
    public za a;
    public pt0 b;
    public int c;
    public int d;

    public mgf() {
        super(null);
        this.c = -1;
    }

    @Override
    public View createView(Context context) {
        u4f u4fVar = new u4f(this, (byte) 4);
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setBackButtonDrawable(new ze0(false));
            this.simpleActionBar.setTitle(f0());
            this.simpleActionBar.setActionBarMenuOnItemClick(u4fVar);
        } else {
            this.actionBar.setBackButtonDrawable(new ze0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(f0());
            this.actionBar.setActionBarMenuOnItemClick(u4fVar);
        }
        this.b = new pt0(context, null, (byte) 4);
        if (!useSimpleActionBar()) {
            bwe.h(ave.U6, null, this.b);
        }
        za zaVar = new za(this, this, new j2b(this, (byte) 11), new lgf(this), new lgf(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, g2i.c(-1.0f, -1));
        pt0 pt0Var = this.b;
        this.fragmentView = pt0Var;
        return pt0Var;
    }

    public void e0(java.util.ArrayList r9, defpackage.kgf r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgf.e0(java.util.ArrayList, kgf):void");
    }

    public CharSequence f0() {
        return rf6.M0(2131752668, null);
    }

    public boolean j0(aff affVar, View view) {
        return false;
    }

    public void i0(aff affVar, View view) {
    }
}
