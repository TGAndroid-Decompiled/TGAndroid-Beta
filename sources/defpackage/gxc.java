package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gxc extends FrameLayout {
    public final ktc a;
    public fxc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public gxc(Activity activity, ktc ktcVar) {
        super(activity);
        this.a = ktcVar;
        setWillNotDraw(true);
        fxc fxcVar = new fxc(activity, ktcVar);
        this.b = fxcVar;
        addView(fxcVar, x2f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, x2f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, x2f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new ab9(2131623946, i, i, true, null);
        this.b.b = new ab9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        fxc fxcVar = new fxc(getContext(), this.a);
        if (i == 2131623963) {
            ab9 ab9Var = new ab9(i, i2, i2, true, null);
            fxcVar.c = ab9Var;
            ab9Var.N(fxcVar);
        } else {
            fxcVar.a = new ab9(i, i2, i2, true, null);
            ab9 ab9Var2 = new ab9(i, i2, i2, true, null);
            fxcVar.b = ab9Var2;
            ab9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        fxcVar.a(i3, z, false);
        fxcVar.setAlpha(0.0f);
        fxcVar.setOnBtnClickedListener(this.b.y);
        addView(fxcVar, x2f.a(53.5f, 53.5f, 1));
        fxc fxcVar2 = this.b;
        this.b = fxcVar;
        fxcVar.animate().alpha(1.0f).setDuration(250L).start();
        fxcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new w88((Object) this, (Object) fxcVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new ab9(2131624203, i, i, true, null);
        this.b.b = new ab9(2131624203, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gxc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(exc excVar) {
        this.b.setOnBtnClickedListener(excVar);
    }
}
