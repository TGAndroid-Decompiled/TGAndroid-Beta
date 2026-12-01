package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class msc extends FrameLayout {
    public final roc a;
    public lsc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public msc(Activity activity, roc rocVar) {
        super(activity);
        this.a = rocVar;
        setWillNotDraw(true);
        lsc lscVar = new lsc(activity, rocVar);
        this.b = lscVar;
        addView(lscVar, vxe.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, vxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, vxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new t69(2131623946, i, i, true, null);
        this.b.b = new t69(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        lsc lscVar = new lsc(getContext(), this.a);
        if (i == 2131623963) {
            t69 t69Var = new t69(i, i2, i2, true, null);
            lscVar.c = t69Var;
            t69Var.M(lscVar);
        } else {
            lscVar.a = new t69(i, i2, i2, true, null);
            t69 t69Var2 = new t69(i, i2, i2, true, null);
            lscVar.b = t69Var2;
            t69Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        lscVar.a(i3, z, false);
        lscVar.setAlpha(0.0f);
        lscVar.setOnBtnClickedListener(this.b.y);
        addView(lscVar, vxe.a(53.5f, 53.5f, 1));
        lsc lscVar2 = this.b;
        this.b = lscVar;
        lscVar.animate().alpha(1.0f).setDuration(250L).start();
        lscVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ki8((Object) this, (Object) lscVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new t69(2131624202, i, i, true, null);
        this.b.b = new t69(2131624202, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(ksc kscVar) {
        this.b.setOnBtnClickedListener(kscVar);
    }
}
