package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class htc extends FrameLayout {
    public final mpc a;
    public gtc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public htc(Activity activity, mpc mpcVar) {
        super(activity);
        this.a = mpcVar;
        setWillNotDraw(true);
        gtc gtcVar = new gtc(activity, mpcVar);
        this.b = gtcVar;
        addView(gtcVar, sye.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, sye.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, sye.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new l79(2131623946, i, i, true, null);
        this.b.b = new l79(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        gtc gtcVar = new gtc(getContext(), this.a);
        if (i == 2131623963) {
            l79 l79Var = new l79(i, i2, i2, true, null);
            gtcVar.c = l79Var;
            l79Var.N(gtcVar);
        } else {
            gtcVar.a = new l79(i, i2, i2, true, null);
            l79 l79Var2 = new l79(i, i2, i2, true, null);
            gtcVar.b = l79Var2;
            l79Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        gtcVar.a(i3, z, false);
        gtcVar.setAlpha(0.0f);
        gtcVar.setOnBtnClickedListener(this.b.y);
        addView(gtcVar, sye.a(53.5f, 53.5f, 1));
        gtc gtcVar2 = this.b;
        this.b = gtcVar;
        gtcVar.animate().alpha(1.0f).setDuration(250L).start();
        gtcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new aj8((Object) this, (Object) gtcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new l79(2131624202, i, i, true, null);
        this.b.b = new l79(2131624202, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(ftc ftcVar) {
        this.b.setOnBtnClickedListener(ftcVar);
    }
}
