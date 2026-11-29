package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class hqc extends FrameLayout {
    public final mmc a;
    public gqc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public hqc(Activity activity, mmc mmcVar) {
        super(activity);
        this.a = mmcVar;
        setWillNotDraw(true);
        gqc gqcVar = new gqc(activity, mmcVar);
        this.b = gqcVar;
        addView(gqcVar, dve.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, dve.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, dve.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new q49(2131623946, i, i, true, null);
        this.b.b = new q49(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        gqc gqcVar = new gqc(getContext(), this.a);
        if (i == 2131623963) {
            q49 q49Var = new q49(i, i2, i2, true, null);
            gqcVar.c = q49Var;
            q49Var.M(gqcVar);
        } else {
            gqcVar.a = new q49(i, i2, i2, true, null);
            q49 q49Var2 = new q49(i, i2, i2, true, null);
            gqcVar.b = q49Var2;
            q49Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        gqcVar.a(i3, z, false);
        gqcVar.setAlpha(0.0f);
        gqcVar.setOnBtnClickedListener(this.b.y);
        addView(gqcVar, dve.a(53.5f, 53.5f, 1));
        gqc gqcVar2 = this.b;
        this.b = gqcVar;
        gqcVar.animate().alpha(1.0f).setDuration(250L).start();
        gqcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new gg8((Object) this, (Object) gqcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new q49(2131624200, i, i, true, null);
        this.b.b = new q49(2131624200, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hqc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(fqc fqcVar) {
        this.b.setOnBtnClickedListener(fqcVar);
    }
}
