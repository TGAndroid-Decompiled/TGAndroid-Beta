package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class nvc extends FrameLayout {
    public final rrc a;
    public mvc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public nvc(Activity activity, rrc rrcVar) {
        super(activity);
        this.a = rrcVar;
        setWillNotDraw(true);
        mvc mvcVar = new mvc(activity, rrcVar);
        this.b = mvcVar;
        addView(mvcVar, b1f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, b1f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, b1f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new z99(2131623946, i, i, true, null);
        this.b.b = new z99(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        mvc mvcVar = new mvc(getContext(), this.a);
        if (i == 2131623963) {
            z99 z99Var = new z99(i, i2, i2, true, null);
            mvcVar.c = z99Var;
            z99Var.N(mvcVar);
        } else {
            mvcVar.a = new z99(i, i2, i2, true, null);
            z99 z99Var2 = new z99(i, i2, i2, true, null);
            mvcVar.b = z99Var2;
            z99Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        mvcVar.a(i3, z, false);
        mvcVar.setAlpha(0.0f);
        mvcVar.setOnBtnClickedListener(this.b.y);
        addView(mvcVar, b1f.a(53.5f, 53.5f, 1));
        mvc mvcVar2 = this.b;
        this.b = mvcVar;
        mvcVar.animate().alpha(1.0f).setDuration(250L).start();
        mvcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new hj8((Object) this, (Object) mvcVar2, (byte) 25)).start();
    }

    public final void c(int i) {
        this.b.a = new z99(2131624203, i, i, true, null);
        this.b.b = new z99(2131624203, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nvc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(lvc lvcVar) {
        this.b.setOnBtnClickedListener(lvcVar);
    }
}
