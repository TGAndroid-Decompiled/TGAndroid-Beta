package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class nda extends g9 {
    public final oda c;

    public nda(oda odaVar, Context context, y73 y73Var) {
        super(context, y73Var, false);
        this.c = odaVar;
    }

    @Override
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(so2.f(0.18f, -16777216, -1));
        oda odaVar = this.c;
        wda wdaVar = odaVar.y;
        vda vdaVar = wdaVar.I;
        if (vdaVar != null && vdaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231935;
        } else if (wdaVar.S.a) {
            i = 2131231930;
        } else {
            i = 2131231929;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744783;
        } else {
            i2 = 2131744784;
        }
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, fj6.M0(i2, null), false, wdaVar.s);
        if (!wdaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final nda b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nda ndaVar = this.b;
                switch (b) {
                    case 0:
                        wda wdaVar2 = ndaVar.c.y;
                        kda kdaVar = wdaVar2.S;
                        if (!kdaVar.a) {
                            kda kdaVar2 = wdaVar2.Q;
                            if (kdaVar2 != null) {
                                kdaVar.a = true;
                                kdaVar2.a = true;
                            } else {
                                kdaVar.a = true;
                            }
                            wdaVar2.g(true);
                            wdaVar2.e();
                            wdaVar2.R.a(wdaVar2);
                        }
                        nda ndaVar2 = wdaVar2.f;
                        if (ndaVar2 != null) {
                            ndaVar2.a();
                            return;
                        }
                        return;
                    default:
                        wda wdaVar3 = ndaVar.c.y;
                        kda kdaVar3 = wdaVar3.S;
                        if (kdaVar3.a) {
                            kda kdaVar4 = wdaVar3.Q;
                            if (kdaVar4 != null) {
                                kdaVar3.a = false;
                                kdaVar4.a = false;
                            } else {
                                kdaVar3.a = false;
                            }
                            wdaVar3.g(true);
                            wdaVar3.e();
                            wdaVar3.R.a(wdaVar3);
                        }
                        nda ndaVar3 = wdaVar3.f;
                        if (ndaVar3 != null) {
                            ndaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!wdaVar.S.a) {
            i3 = 2131231933;
        } else {
            i3 = 2131231932;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, fj6.M0(2131744782, null), false, wdaVar.s);
        if (wdaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final nda b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nda ndaVar = this.b;
                switch (b) {
                    case 0:
                        wda wdaVar2 = ndaVar.c.y;
                        kda kdaVar = wdaVar2.S;
                        if (!kdaVar.a) {
                            kda kdaVar2 = wdaVar2.Q;
                            if (kdaVar2 != null) {
                                kdaVar.a = true;
                                kdaVar2.a = true;
                            } else {
                                kdaVar.a = true;
                            }
                            wdaVar2.g(true);
                            wdaVar2.e();
                            wdaVar2.R.a(wdaVar2);
                        }
                        nda ndaVar2 = wdaVar2.f;
                        if (ndaVar2 != null) {
                            ndaVar2.a();
                            return;
                        }
                        return;
                    default:
                        wda wdaVar3 = ndaVar.c.y;
                        kda kdaVar3 = wdaVar3.S;
                        if (kdaVar3.a) {
                            kda kdaVar4 = wdaVar3.Q;
                            if (kdaVar4 != null) {
                                kdaVar3.a = false;
                                kdaVar4.a = false;
                            } else {
                                kdaVar3.a = false;
                            }
                            wdaVar3.g(true);
                            wdaVar3.e();
                            wdaVar3.R.a(wdaVar3);
                        }
                        nda ndaVar3 = wdaVar3.f;
                        if (ndaVar3 != null) {
                            ndaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(yle.B8, wdaVar.s, odaVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, euh.o(-1, 8));
        if (z) {
            i4 = 2131743918;
        } else {
            i4 = 2131743861;
        }
        String M0 = fj6.M0(i4, null);
        y73 y73Var = wdaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        ane.X(textView, yle.d5, y73Var);
        textView.setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(nm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, euh.o(-1, -2));
    }
}
