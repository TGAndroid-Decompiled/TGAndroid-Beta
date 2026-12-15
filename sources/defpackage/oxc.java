package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class oxc extends FrameLayout {
    public final stc a;
    public nxc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public oxc(Activity activity, stc stcVar) {
        super(activity);
        this.a = stcVar;
        setWillNotDraw(true);
        nxc nxcVar = new nxc(activity, stcVar);
        this.b = nxcVar;
        addView(nxcVar, h3f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, h3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, h3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new db9(2131623946, i, i, true, null);
        this.b.b = new db9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        nxc nxcVar = new nxc(getContext(), this.a);
        if (i == 2131623963) {
            db9 db9Var = new db9(i, i2, i2, true, null);
            nxcVar.c = db9Var;
            db9Var.N(nxcVar);
        } else {
            nxcVar.a = new db9(i, i2, i2, true, null);
            db9 db9Var2 = new db9(i, i2, i2, true, null);
            nxcVar.b = db9Var2;
            db9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        nxcVar.a(i3, z, false);
        nxcVar.setAlpha(0.0f);
        nxcVar.setOnBtnClickedListener(this.b.y);
        addView(nxcVar, h3f.a(53.5f, 53.5f, 1));
        nxc nxcVar2 = this.b;
        this.b = nxcVar;
        nxcVar.animate().alpha(1.0f).setDuration(250L).start();
        nxcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new z88((Object) this, (Object) nxcVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new db9(2131624203, i, i, true, null);
        this.b.b = new db9(2131624203, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oxc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(mxc mxcVar) {
        this.b.setOnBtnClickedListener(mxcVar);
    }
}
