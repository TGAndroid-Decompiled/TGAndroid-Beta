package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class c8d extends FrameLayout {
    public final e4d a;
    public b8d b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public c8d(Activity activity, e4d e4dVar) {
        super(activity);
        this.a = e4dVar;
        setWillNotDraw(true);
        b8d b8dVar = new b8d(activity, e4dVar);
        this.b = b8dVar;
        addView(b8dVar, zdf.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, zdf.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, zdf.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new bi9(2131623946, i, i, true, null);
        this.b.b = new bi9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        b8d b8dVar = new b8d(getContext(), this.a);
        if (i == 2131623963) {
            bi9 bi9Var = new bi9(i, i2, i2, true, null);
            b8dVar.c = bi9Var;
            bi9Var.N(b8dVar);
        } else {
            b8dVar.a = new bi9(i, i2, i2, true, null);
            bi9 bi9Var2 = new bi9(i, i2, i2, true, null);
            b8dVar.b = bi9Var2;
            bi9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        b8dVar.a(i3, z, false);
        b8dVar.setAlpha(0.0f);
        b8dVar.setOnBtnClickedListener(this.b.y);
        addView(b8dVar, zdf.a(53.5f, 53.5f, 1));
        b8d b8dVar2 = this.b;
        this.b = b8dVar;
        b8dVar.animate().alpha(1.0f).setDuration(250L).start();
        b8dVar2.animate().alpha(0.0f).setDuration(250L).setListener(new sf8((Object) this, (Object) b8dVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new bi9(2131624216, i, i, true, null);
        this.b.b = new bi9(2131624216, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8d.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(a8d a8dVar) {
        this.b.setOnBtnClickedListener(a8dVar);
    }
}
