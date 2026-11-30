package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class hrc extends FrameLayout {
    public final jnc a;
    public grc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public hrc(Activity activity, jnc jncVar) {
        super(activity);
        this.a = jncVar;
        setWillNotDraw(true);
        grc grcVar = new grc(activity, jncVar);
        this.b = grcVar;
        addView(grcVar, rwe.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, rwe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, rwe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new p59(2131623946, i, i, true, null);
        this.b.b = new p59(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        grc grcVar = new grc(getContext(), this.a);
        if (i == 2131623963) {
            p59 p59Var = new p59(i, i2, i2, true, null);
            grcVar.c = p59Var;
            p59Var.M(grcVar);
        } else {
            grcVar.a = new p59(i, i2, i2, true, null);
            p59 p59Var2 = new p59(i, i2, i2, true, null);
            grcVar.b = p59Var2;
            p59Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        grcVar.a(i3, z, false);
        grcVar.setAlpha(0.0f);
        grcVar.setOnBtnClickedListener(this.b.y);
        addView(grcVar, rwe.a(53.5f, 53.5f, 1));
        grc grcVar2 = this.b;
        this.b = grcVar;
        grcVar.animate().alpha(1.0f).setDuration(250L).start();
        grcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new fh8((Object) this, (Object) grcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new p59(2131624202, i, i, true, null);
        this.b.b = new p59(2131624202, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hrc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(frc frcVar) {
        this.b.setOnBtnClickedListener(frcVar);
    }
}
