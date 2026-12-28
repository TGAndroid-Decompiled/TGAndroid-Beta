package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class tba extends g9 {
    public final uba c;

    public tba(uba ubaVar, Context context, x73 x73Var) {
        super(context, x73Var, false);
        this.c = ubaVar;
    }

    @Override
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(ro2.f(0.18f, -16777216, -1));
        uba ubaVar = this.c;
        cca ccaVar = ubaVar.y;
        bca bcaVar = ccaVar.I;
        if (bcaVar != null && bcaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231935;
        } else if (ccaVar.S.a) {
            i = 2131231930;
        } else {
            i = 2131231929;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744816;
        } else {
            i2 = 2131744817;
        }
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, ki6.M0(i2, null), false, ccaVar.s);
        if (!ccaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final tba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tba tbaVar = this.b;
                switch (b) {
                    case 0:
                        cca ccaVar2 = tbaVar.c.y;
                        qba qbaVar = ccaVar2.S;
                        if (!qbaVar.a) {
                            qba qbaVar2 = ccaVar2.Q;
                            if (qbaVar2 != null) {
                                qbaVar.a = true;
                                qbaVar2.a = true;
                            } else {
                                qbaVar.a = true;
                            }
                            ccaVar2.g(true);
                            ccaVar2.e();
                            ccaVar2.R.a(ccaVar2);
                        }
                        tba tbaVar2 = ccaVar2.f;
                        if (tbaVar2 != null) {
                            tbaVar2.a();
                            return;
                        }
                        return;
                    default:
                        cca ccaVar3 = tbaVar.c.y;
                        qba qbaVar3 = ccaVar3.S;
                        if (qbaVar3.a) {
                            qba qbaVar4 = ccaVar3.Q;
                            if (qbaVar4 != null) {
                                qbaVar3.a = false;
                                qbaVar4.a = false;
                            } else {
                                qbaVar3.a = false;
                            }
                            ccaVar3.g(true);
                            ccaVar3.e();
                            ccaVar3.R.a(ccaVar3);
                        }
                        tba tbaVar3 = ccaVar3.f;
                        if (tbaVar3 != null) {
                            tbaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!ccaVar.S.a) {
            i3 = 2131231933;
        } else {
            i3 = 2131231932;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, ki6.M0(2131744815, null), false, ccaVar.s);
        if (ccaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final tba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tba tbaVar = this.b;
                switch (b) {
                    case 0:
                        cca ccaVar2 = tbaVar.c.y;
                        qba qbaVar = ccaVar2.S;
                        if (!qbaVar.a) {
                            qba qbaVar2 = ccaVar2.Q;
                            if (qbaVar2 != null) {
                                qbaVar.a = true;
                                qbaVar2.a = true;
                            } else {
                                qbaVar.a = true;
                            }
                            ccaVar2.g(true);
                            ccaVar2.e();
                            ccaVar2.R.a(ccaVar2);
                        }
                        tba tbaVar2 = ccaVar2.f;
                        if (tbaVar2 != null) {
                            tbaVar2.a();
                            return;
                        }
                        return;
                    default:
                        cca ccaVar3 = tbaVar.c.y;
                        qba qbaVar3 = ccaVar3.S;
                        if (qbaVar3.a) {
                            qba qbaVar4 = ccaVar3.Q;
                            if (qbaVar4 != null) {
                                qbaVar3.a = false;
                                qbaVar4.a = false;
                            } else {
                                qbaVar3.a = false;
                            }
                            ccaVar3.g(true);
                            ccaVar3.e();
                            ccaVar3.R.a(ccaVar3);
                        }
                        tba tbaVar3 = ccaVar3.f;
                        if (tbaVar3 != null) {
                            tbaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(aje.B8, ccaVar.s, ubaVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, nqh.o(-1, 8));
        if (z) {
            i4 = 2131743952;
        } else {
            i4 = 2131743895;
        }
        String M0 = ki6.M0(i4, null);
        x73 x73Var = ccaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        cke.X(textView, aje.d5, x73Var);
        textView.setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(nm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, nqh.o(-1, -2));
    }
}
