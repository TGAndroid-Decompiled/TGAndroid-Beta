package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class oad extends FrameLayout {
    public final o6d a;
    public nad b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public oad(Activity activity, o6d o6dVar) {
        super(activity);
        this.a = o6dVar;
        setWillNotDraw(true);
        nad nadVar = new nad(activity, o6dVar);
        this.b = nadVar;
        addView(nadVar, mgf.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, mgf.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, mgf.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new vj9(2131623946, i, i, true, null);
        this.b.b = new vj9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        nad nadVar = new nad(getContext(), this.a);
        if (i == 2131623963) {
            vj9 vj9Var = new vj9(i, i2, i2, true, null);
            nadVar.c = vj9Var;
            vj9Var.N(nadVar);
        } else {
            nadVar.a = new vj9(i, i2, i2, true, null);
            vj9 vj9Var2 = new vj9(i, i2, i2, true, null);
            nadVar.b = vj9Var2;
            vj9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        nadVar.a(i3, z, false);
        nadVar.setAlpha(0.0f);
        nadVar.setOnBtnClickedListener(this.b.y);
        addView(nadVar, mgf.a(53.5f, 53.5f, 1));
        nad nadVar2 = this.b;
        this.b = nadVar;
        nadVar.animate().alpha(1.0f).setDuration(250L).start();
        nadVar2.animate().alpha(0.0f).setDuration(250L).setListener(new fh8((Object) this, (Object) nadVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new vj9(2131624217, i, i, true, null);
        this.b.b = new vj9(2131624217, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oad.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(mad madVar) {
        this.b.setOnBtnClickedListener(madVar);
    }
}
