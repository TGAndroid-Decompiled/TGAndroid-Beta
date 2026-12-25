package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class dla extends i9 {
    public final ela c;

    public dla(ela elaVar, Context context, ab3 ab3Var) {
        super(context, ab3Var, false);
        this.c = elaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(mr2.f(0.18f, -16777216, -1));
        ela elaVar = this.c;
        mla mlaVar = elaVar.y;
        lla llaVar = mlaVar.I;
        if (llaVar != null && llaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231935;
        } else if (mlaVar.S.a) {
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
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, uo6.M0(i2, null), false, mlaVar.s);
        if (!mlaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final dla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dla dlaVar = this.b;
                switch (b) {
                    case 0:
                        mla mlaVar2 = dlaVar.c.y;
                        ala alaVar = mlaVar2.S;
                        if (!alaVar.a) {
                            ala alaVar2 = mlaVar2.Q;
                            if (alaVar2 != null) {
                                alaVar.a = true;
                                alaVar2.a = true;
                            } else {
                                alaVar.a = true;
                            }
                            mlaVar2.g(true);
                            mlaVar2.e();
                            mlaVar2.R.a(mlaVar2);
                        }
                        dla dlaVar2 = mlaVar2.f;
                        if (dlaVar2 != null) {
                            dlaVar2.a();
                            return;
                        }
                        return;
                    default:
                        mla mlaVar3 = dlaVar.c.y;
                        ala alaVar3 = mlaVar3.S;
                        if (alaVar3.a) {
                            ala alaVar4 = mlaVar3.Q;
                            if (alaVar4 != null) {
                                alaVar3.a = false;
                                alaVar4.a = false;
                            } else {
                                alaVar3.a = false;
                            }
                            mlaVar3.g(true);
                            mlaVar3.e();
                            mlaVar3.R.a(mlaVar3);
                        }
                        dla dlaVar3 = mlaVar3.f;
                        if (dlaVar3 != null) {
                            dlaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!mlaVar.S.a) {
            i3 = 2131231933;
        } else {
            i3 = 2131231932;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, uo6.M0(2131744815, null), false, mlaVar.s);
        if (mlaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final dla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dla dlaVar = this.b;
                switch (b) {
                    case 0:
                        mla mlaVar2 = dlaVar.c.y;
                        ala alaVar = mlaVar2.S;
                        if (!alaVar.a) {
                            ala alaVar2 = mlaVar2.Q;
                            if (alaVar2 != null) {
                                alaVar.a = true;
                                alaVar2.a = true;
                            } else {
                                alaVar.a = true;
                            }
                            mlaVar2.g(true);
                            mlaVar2.e();
                            mlaVar2.R.a(mlaVar2);
                        }
                        dla dlaVar2 = mlaVar2.f;
                        if (dlaVar2 != null) {
                            dlaVar2.a();
                            return;
                        }
                        return;
                    default:
                        mla mlaVar3 = dlaVar.c.y;
                        ala alaVar3 = mlaVar3.S;
                        if (alaVar3.a) {
                            ala alaVar4 = mlaVar3.Q;
                            if (alaVar4 != null) {
                                alaVar3.a = false;
                                alaVar4.a = false;
                            } else {
                                alaVar3.a = false;
                            }
                            mlaVar3.g(true);
                            mlaVar3.e();
                            mlaVar3.R.a(mlaVar3);
                        }
                        dla dlaVar3 = mlaVar3.f;
                        if (dlaVar3 != null) {
                            dlaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(d7c.B8, mlaVar.s, elaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, eff.o(-1, 8));
        if (z) {
            i4 = 2131743952;
        } else {
            i4 = 2131743895;
        }
        String M0 = uo6.M0(i4, null);
        ab3 ab3Var = mlaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        f8c.X(textView, d7c.d5, ab3Var);
        textView.setPadding(cn.M(13.0f), cn.M(8.0f), cn.M(13.0f), cn.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(cn.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, eff.o(-1, -2));
    }
}
