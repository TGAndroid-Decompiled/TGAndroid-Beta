package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class rca extends i9 {
    public final sca c;

    public rca(sca scaVar, Context context, s83 s83Var) {
        super(context, s83Var, false);
        this.c = scaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(hp2.f(0.18f, -16777216, -1));
        sca scaVar = this.c;
        ada adaVar = scaVar.y;
        zca zcaVar = adaVar.F;
        if (zcaVar != null && zcaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231930;
        } else if (adaVar.P.a) {
            i = 2131231925;
        } else {
            i = 2131231924;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744923;
        } else {
            i2 = 2131744924;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, ki6.M0(i2, null), false, adaVar.s);
        if (!adaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final rca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rca rcaVar = this.b;
                switch (b) {
                    case 0:
                        ada adaVar2 = rcaVar.c.y;
                        oca ocaVar = adaVar2.P;
                        if (!ocaVar.a) {
                            oca ocaVar2 = adaVar2.N;
                            if (ocaVar2 != null) {
                                ocaVar.a = true;
                                ocaVar2.a = true;
                            } else {
                                ocaVar.a = true;
                            }
                            adaVar2.g(true);
                            adaVar2.e();
                            adaVar2.O.a(adaVar2);
                        }
                        rca rcaVar2 = adaVar2.f;
                        if (rcaVar2 != null) {
                            rcaVar2.a();
                            return;
                        }
                        return;
                    default:
                        ada adaVar3 = rcaVar.c.y;
                        oca ocaVar3 = adaVar3.P;
                        if (ocaVar3.a) {
                            oca ocaVar4 = adaVar3.N;
                            if (ocaVar4 != null) {
                                ocaVar3.a = false;
                                ocaVar4.a = false;
                            } else {
                                ocaVar3.a = false;
                            }
                            adaVar3.g(true);
                            adaVar3.e();
                            adaVar3.O.a(adaVar3);
                        }
                        rca rcaVar3 = adaVar3.f;
                        if (rcaVar3 != null) {
                            rcaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!adaVar.P.a) {
            i3 = 2131231928;
        } else {
            i3 = 2131231927;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, ki6.M0(2131744922, null), false, adaVar.s);
        if (adaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final rca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rca rcaVar = this.b;
                switch (b) {
                    case 0:
                        ada adaVar2 = rcaVar.c.y;
                        oca ocaVar = adaVar2.P;
                        if (!ocaVar.a) {
                            oca ocaVar2 = adaVar2.N;
                            if (ocaVar2 != null) {
                                ocaVar.a = true;
                                ocaVar2.a = true;
                            } else {
                                ocaVar.a = true;
                            }
                            adaVar2.g(true);
                            adaVar2.e();
                            adaVar2.O.a(adaVar2);
                        }
                        rca rcaVar2 = adaVar2.f;
                        if (rcaVar2 != null) {
                            rcaVar2.a();
                            return;
                        }
                        return;
                    default:
                        ada adaVar3 = rcaVar.c.y;
                        oca ocaVar3 = adaVar3.P;
                        if (ocaVar3.a) {
                            oca ocaVar4 = adaVar3.N;
                            if (ocaVar4 != null) {
                                ocaVar3.a = false;
                                ocaVar4.a = false;
                            } else {
                                ocaVar3.a = false;
                            }
                            adaVar3.g(true);
                            adaVar3.e();
                            adaVar3.O.a(adaVar3);
                        }
                        rca rcaVar3 = adaVar3.f;
                        if (rcaVar3 != null) {
                            rcaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(gyb.B8, adaVar.s, scaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, l3f.o(-1, 8));
        if (z) {
            i4 = 2131744059;
        } else {
            i4 = 2131744002;
        }
        String M0 = ki6.M0(i4, null);
        s83 s83Var = adaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        izb.X(textView, gyb.d5, s83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, l3f.o(-1, -2));
    }
}
