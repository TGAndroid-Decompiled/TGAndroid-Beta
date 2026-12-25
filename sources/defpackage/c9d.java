package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class c9d extends FrameLayout {
    public final d5d a;
    public b9d b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public c9d(Activity activity, d5d d5dVar) {
        super(activity);
        this.a = d5dVar;
        setWillNotDraw(true);
        b9d b9dVar = new b9d(activity, d5dVar);
        this.b = b9dVar;
        addView(b9dVar, eff.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, eff.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, eff.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new vi9(2131623946, i, i, true, null);
        this.b.b = new vi9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        b9d b9dVar = new b9d(getContext(), this.a);
        if (i == 2131623963) {
            vi9 vi9Var = new vi9(i, i2, i2, true, null);
            b9dVar.c = vi9Var;
            vi9Var.N(b9dVar);
        } else {
            b9dVar.a = new vi9(i, i2, i2, true, null);
            vi9 vi9Var2 = new vi9(i, i2, i2, true, null);
            b9dVar.b = vi9Var2;
            vi9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        b9dVar.a(i3, z, false);
        b9dVar.setAlpha(0.0f);
        b9dVar.setOnBtnClickedListener(this.b.y);
        addView(b9dVar, eff.a(53.5f, 53.5f, 1));
        b9d b9dVar2 = this.b;
        this.b = b9dVar;
        b9dVar.animate().alpha(1.0f).setDuration(250L).start();
        b9dVar2.animate().alpha(0.0f).setDuration(250L).setListener(new fg8((Object) this, (Object) b9dVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new vi9(2131624217, i, i, true, null);
        this.b.b = new vi9(2131624217, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9d.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(a9d a9dVar) {
        this.b.setOnBtnClickedListener(a9dVar);
    }
}
