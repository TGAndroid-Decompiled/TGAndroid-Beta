package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class hsc extends FrameLayout {
    public final koc a;
    public gsc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public hsc(Activity activity, koc kocVar) {
        super(activity);
        this.a = kocVar;
        setWillNotDraw(true);
        gsc gscVar = new gsc(activity, kocVar);
        this.b = gscVar;
        addView(gscVar, rxe.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, rxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, rxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new o69(2131623946, i, i, true, null);
        this.b.b = new o69(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        gsc gscVar = new gsc(getContext(), this.a);
        if (i == 2131623963) {
            o69 o69Var = new o69(i, i2, i2, true, null);
            gscVar.c = o69Var;
            o69Var.M(gscVar);
        } else {
            gscVar.a = new o69(i, i2, i2, true, null);
            o69 o69Var2 = new o69(i, i2, i2, true, null);
            gscVar.b = o69Var2;
            o69Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        gscVar.a(i3, z, false);
        gscVar.setAlpha(0.0f);
        gscVar.setOnBtnClickedListener(this.b.y);
        addView(gscVar, rxe.a(53.5f, 53.5f, 1));
        gsc gscVar2 = this.b;
        this.b = gscVar;
        gscVar.animate().alpha(1.0f).setDuration(250L).start();
        gscVar2.animate().alpha(0.0f).setDuration(250L).setListener(new gi8((Object) this, (Object) gscVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new o69(2131624202, i, i, true, null);
        this.b.b = new o69(2131624202, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hsc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(fsc fscVar) {
        this.b.setOnBtnClickedListener(fscVar);
    }
}
