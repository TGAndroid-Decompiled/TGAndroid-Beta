package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class a1d extends FrameLayout {
    public final dxc a;
    public z0d b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public a1d(Activity activity, dxc dxcVar) {
        super(activity);
        this.a = dxcVar;
        setWillNotDraw(true);
        z0d z0dVar = new z0d(activity, dxcVar);
        this.b = z0dVar;
        addView(z0dVar, n6f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, n6f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, n6f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new cd9(2131623946, i, i, true, null);
        this.b.b = new cd9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        z0d z0dVar = new z0d(getContext(), this.a);
        if (i == 2131623963) {
            cd9 cd9Var = new cd9(i, i2, i2, true, null);
            z0dVar.c = cd9Var;
            cd9Var.N(z0dVar);
        } else {
            z0dVar.a = new cd9(i, i2, i2, true, null);
            cd9 cd9Var2 = new cd9(i, i2, i2, true, null);
            z0dVar.b = cd9Var2;
            cd9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        z0dVar.a(i3, z, false);
        z0dVar.setAlpha(0.0f);
        z0dVar.setOnBtnClickedListener(this.b.y);
        addView(z0dVar, n6f.a(53.5f, 53.5f, 1));
        z0d z0dVar2 = this.b;
        this.b = z0dVar;
        z0dVar.animate().alpha(1.0f).setDuration(250L).start();
        z0dVar2.animate().alpha(0.0f).setDuration(250L).setListener(new sa8((Object) this, (Object) z0dVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new cd9(2131624204, i, i, true, null);
        this.b.b = new cd9(2131624204, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1d.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(y0d y0dVar) {
        this.b.setOnBtnClickedListener(y0dVar);
    }
}
