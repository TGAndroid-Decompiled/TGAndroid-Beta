package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gkf extends FrameLayout {
    public final jgf a;
    public fkf b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public gkf(Activity activity, jgf jgfVar) {
        super(activity);
        this.a = jgfVar;
        setWillNotDraw(true);
        fkf fkfVar = new fkf(activity, jgfVar);
        this.b = fkfVar;
        addView(fkfVar, nqh.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, nqh.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, nqh.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new pa9(2131623946, i, i, true, null);
        this.b.b = new pa9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        fkf fkfVar = new fkf(getContext(), this.a);
        if (i == 2131623963) {
            pa9 pa9Var = new pa9(i, i2, i2, true, null);
            fkfVar.c = pa9Var;
            pa9Var.N(fkfVar);
        } else {
            fkfVar.a = new pa9(i, i2, i2, true, null);
            pa9 pa9Var2 = new pa9(i, i2, i2, true, null);
            fkfVar.b = pa9Var2;
            pa9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        fkfVar.a(i3, z, false);
        fkfVar.setAlpha(0.0f);
        fkfVar.setOnBtnClickedListener(this.b.y);
        addView(fkfVar, nqh.a(53.5f, 53.5f, 1));
        fkf fkfVar2 = this.b;
        this.b = fkfVar;
        fkfVar.animate().alpha(1.0f).setDuration(250L).start();
        fkfVar2.animate().alpha(0.0f).setDuration(250L).setListener(new e98((Object) this, (Object) fkfVar2, (byte) 27)).start();
    }

    public final void c(int i) {
        this.b.a = new pa9(2131624217, i, i, true, null);
        this.b.b = new pa9(2131624217, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkf.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(ekf ekfVar) {
        this.b.setOnBtnClickedListener(ekfVar);
    }
}
