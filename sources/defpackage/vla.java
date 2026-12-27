package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class vla extends i9 {
    public final wla c;

    public vla(wla wlaVar, Context context, ua3 ua3Var) {
        super(context, ua3Var, false);
        this.c = wlaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(gr2.f(0.18f, -16777216, -1));
        wla wlaVar = this.c;
        ema emaVar = wlaVar.y;
        dma dmaVar = emaVar.I;
        if (dmaVar != null && dmaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231935;
        } else if (emaVar.S.a) {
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
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, qo6.M0(i2, null), false, emaVar.s);
        if (!emaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final vla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vla vlaVar = this.b;
                switch (b) {
                    case 0:
                        ema emaVar2 = vlaVar.c.y;
                        sla slaVar = emaVar2.S;
                        if (!slaVar.a) {
                            sla slaVar2 = emaVar2.Q;
                            if (slaVar2 != null) {
                                slaVar.a = true;
                                slaVar2.a = true;
                            } else {
                                slaVar.a = true;
                            }
                            emaVar2.g(true);
                            emaVar2.e();
                            emaVar2.R.a(emaVar2);
                        }
                        vla vlaVar2 = emaVar2.f;
                        if (vlaVar2 != null) {
                            vlaVar2.a();
                            return;
                        }
                        return;
                    default:
                        ema emaVar3 = vlaVar.c.y;
                        sla slaVar3 = emaVar3.S;
                        if (slaVar3.a) {
                            sla slaVar4 = emaVar3.Q;
                            if (slaVar4 != null) {
                                slaVar3.a = false;
                                slaVar4.a = false;
                            } else {
                                slaVar3.a = false;
                            }
                            emaVar3.g(true);
                            emaVar3.e();
                            emaVar3.R.a(emaVar3);
                        }
                        vla vlaVar3 = emaVar3.f;
                        if (vlaVar3 != null) {
                            vlaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!emaVar.S.a) {
            i3 = 2131231933;
        } else {
            i3 = 2131231932;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, qo6.M0(2131744815, null), false, emaVar.s);
        if (emaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final vla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vla vlaVar = this.b;
                switch (b) {
                    case 0:
                        ema emaVar2 = vlaVar.c.y;
                        sla slaVar = emaVar2.S;
                        if (!slaVar.a) {
                            sla slaVar2 = emaVar2.Q;
                            if (slaVar2 != null) {
                                slaVar.a = true;
                                slaVar2.a = true;
                            } else {
                                slaVar.a = true;
                            }
                            emaVar2.g(true);
                            emaVar2.e();
                            emaVar2.R.a(emaVar2);
                        }
                        vla vlaVar2 = emaVar2.f;
                        if (vlaVar2 != null) {
                            vlaVar2.a();
                            return;
                        }
                        return;
                    default:
                        ema emaVar3 = vlaVar.c.y;
                        sla slaVar3 = emaVar3.S;
                        if (slaVar3.a) {
                            sla slaVar4 = emaVar3.Q;
                            if (slaVar4 != null) {
                                slaVar3.a = false;
                                slaVar4.a = false;
                            } else {
                                slaVar3.a = false;
                            }
                            emaVar3.g(true);
                            emaVar3.e();
                            emaVar3.R.a(emaVar3);
                        }
                        vla vlaVar3 = emaVar3.f;
                        if (vlaVar3 != null) {
                            vlaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(ord.B8, emaVar.s, wlaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, tzg.o(-1, 8));
        if (z) {
            i4 = 2131743952;
        } else {
            i4 = 2131743895;
        }
        String M0 = qo6.M0(i4, null);
        ua3 ua3Var = emaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        qsd.X(textView, ord.d5, ua3Var);
        textView.setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(an.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, tzg.o(-1, -2));
    }
}
