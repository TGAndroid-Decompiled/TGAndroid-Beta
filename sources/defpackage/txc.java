package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class txc extends FrameLayout {
    public final wtc a;
    public sxc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public txc(Activity activity, wtc wtcVar) {
        super(activity);
        this.a = wtcVar;
        setWillNotDraw(true);
        sxc sxcVar = new sxc(activity, wtcVar);
        this.b = sxcVar;
        addView(sxcVar, l3f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, l3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, l3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new gb9(2131623946, i, i, true, null);
        this.b.b = new gb9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        sxc sxcVar = new sxc(getContext(), this.a);
        if (i == 2131623963) {
            gb9 gb9Var = new gb9(i, i2, i2, true, null);
            sxcVar.c = gb9Var;
            gb9Var.N(sxcVar);
        } else {
            sxcVar.a = new gb9(i, i2, i2, true, null);
            gb9 gb9Var2 = new gb9(i, i2, i2, true, null);
            sxcVar.b = gb9Var2;
            gb9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        sxcVar.a(i3, z, false);
        sxcVar.setAlpha(0.0f);
        sxcVar.setOnBtnClickedListener(this.b.y);
        addView(sxcVar, l3f.a(53.5f, 53.5f, 1));
        sxc sxcVar2 = this.b;
        this.b = sxcVar;
        sxcVar.animate().alpha(1.0f).setDuration(250L).start();
        sxcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new c98((Object) this, (Object) sxcVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new gb9(2131624203, i, i, true, null);
        this.b.b = new gb9(2131624203, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.txc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(rxc rxcVar) {
        this.b.setOnBtnClickedListener(rxcVar);
    }
}
