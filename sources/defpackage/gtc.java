package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gtc extends FrameLayout {
    public final lpc a;
    public ftc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public gtc(Activity activity, lpc lpcVar) {
        super(activity);
        this.a = lpcVar;
        setWillNotDraw(true);
        ftc ftcVar = new ftc(activity, lpcVar);
        this.b = ftcVar;
        addView(ftcVar, sye.a(53.5f, 53.5f, 1));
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
        this.b.a = new k79(2131623946, i, i, true, null);
        this.b.b = new k79(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        ftc ftcVar = new ftc(getContext(), this.a);
        if (i == 2131623963) {
            k79 k79Var = new k79(i, i2, i2, true, null);
            ftcVar.c = k79Var;
            k79Var.N(ftcVar);
        } else {
            ftcVar.a = new k79(i, i2, i2, true, null);
            k79 k79Var2 = new k79(i, i2, i2, true, null);
            ftcVar.b = k79Var2;
            k79Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        ftcVar.a(i3, z, false);
        ftcVar.setAlpha(0.0f);
        ftcVar.setOnBtnClickedListener(this.b.y);
        addView(ftcVar, sye.a(53.5f, 53.5f, 1));
        ftc ftcVar2 = this.b;
        this.b = ftcVar;
        ftcVar.animate().alpha(1.0f).setDuration(250L).start();
        ftcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new zi8((Object) this, (Object) ftcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new k79(2131624202, i, i, true, null);
        this.b.b = new k79(2131624202, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gtc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(etc etcVar) {
        this.b.setOnBtnClickedListener(etcVar);
    }
}
