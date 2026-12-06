package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class dvc extends FrameLayout {
    public final irc a;
    public cvc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public dvc(Activity activity, irc ircVar) {
        super(activity);
        this.a = ircVar;
        setWillNotDraw(true);
        cvc cvcVar = new cvc(activity, ircVar);
        this.b = cvcVar;
        addView(cvcVar, n0f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, n0f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, n0f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new d99(2131623946, i, i, true, null);
        this.b.b = new d99(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        cvc cvcVar = new cvc(getContext(), this.a);
        if (i == 2131623963) {
            d99 d99Var = new d99(i, i2, i2, true, null);
            cvcVar.c = d99Var;
            d99Var.N(cvcVar);
        } else {
            cvcVar.a = new d99(i, i2, i2, true, null);
            d99 d99Var2 = new d99(i, i2, i2, true, null);
            cvcVar.b = d99Var2;
            d99Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        cvcVar.a(i3, z, false);
        cvcVar.setAlpha(0.0f);
        cvcVar.setOnBtnClickedListener(this.b.y);
        addView(cvcVar, n0f.a(53.5f, 53.5f, 1));
        cvc cvcVar2 = this.b;
        this.b = cvcVar;
        cvcVar.animate().alpha(1.0f).setDuration(250L).start();
        cvcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new li8((Object) this, (Object) cvcVar2, (byte) 25)).start();
    }

    public final void c(int i) {
        this.b.a = new d99(2131624203, i, i, true, null);
        this.b.b = new d99(2131624203, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dvc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(bvc bvcVar) {
        this.b.setOnBtnClickedListener(bvcVar);
    }
}
