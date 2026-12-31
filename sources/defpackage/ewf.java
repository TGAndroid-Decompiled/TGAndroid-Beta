package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ewf extends FrameLayout {
    public final ksf a;
    public dwf b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public ewf(Activity activity, ksf ksfVar) {
        super(activity);
        this.a = ksfVar;
        setWillNotDraw(true);
        dwf dwfVar = new dwf(activity, ksfVar);
        this.b = dwfVar;
        addView(dwfVar, g2i.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, g2i.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, g2i.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new a79(2131623946, i, i, true, null);
        this.b.b = new a79(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        dwf dwfVar = new dwf(getContext(), this.a);
        if (i == 2131623963) {
            a79 a79Var = new a79(i, i2, i2, true, null);
            dwfVar.c = a79Var;
            a79Var.N(dwfVar);
        } else {
            dwfVar.a = new a79(i, i2, i2, true, null);
            a79 a79Var2 = new a79(i, i2, i2, true, null);
            dwfVar.b = a79Var2;
            a79Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        dwfVar.a(i3, z, false);
        dwfVar.setAlpha(0.0f);
        dwfVar.setOnBtnClickedListener(this.b.y);
        addView(dwfVar, g2i.a(53.5f, 53.5f, 1));
        dwf dwfVar2 = this.b;
        this.b = dwfVar;
        dwfVar.animate().alpha(1.0f).setDuration(250L).start();
        dwfVar2.animate().alpha(0.0f).setDuration(250L).setListener(new j68((Object) this, (Object) dwfVar2, (byte) 27)).start();
    }

    public final void c(int i) {
        this.b.a = new a79(2131624217, i, i, true, null);
        this.b.b = new a79(2131624217, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewf.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(cwf cwfVar) {
        this.b.setOnBtnClickedListener(cwfVar);
    }
}
