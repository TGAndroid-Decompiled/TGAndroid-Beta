package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class nea extends i9 {
    public final oea c;

    public nea(oea oeaVar, Context context, n83 n83Var) {
        super(context, n83Var, false);
        this.c = oeaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(fp2.f(0.18f, -16777216, -1));
        oea oeaVar = this.c;
        wea weaVar = oeaVar.y;
        vea veaVar = weaVar.F;
        if (veaVar != null && veaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231934;
        } else if (weaVar.P.a) {
            i = 2131231929;
        } else {
            i = 2131231928;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744844;
        } else {
            i2 = 2131744845;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, wi6.M0(i2, null), false, weaVar.s);
        if (!weaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final nea b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nea neaVar = this.b;
                switch (b) {
                    case 0:
                        wea weaVar2 = neaVar.c.y;
                        kea keaVar = weaVar2.P;
                        if (!keaVar.a) {
                            kea keaVar2 = weaVar2.N;
                            if (keaVar2 != null) {
                                keaVar.a = true;
                                keaVar2.a = true;
                            } else {
                                keaVar.a = true;
                            }
                            weaVar2.g(true);
                            weaVar2.e();
                            weaVar2.O.a(weaVar2);
                        }
                        nea neaVar2 = weaVar2.f;
                        if (neaVar2 != null) {
                            neaVar2.a();
                            return;
                        }
                        return;
                    default:
                        wea weaVar3 = neaVar.c.y;
                        kea keaVar3 = weaVar3.P;
                        if (keaVar3.a) {
                            kea keaVar4 = weaVar3.N;
                            if (keaVar4 != null) {
                                keaVar3.a = false;
                                keaVar4.a = false;
                            } else {
                                keaVar3.a = false;
                            }
                            weaVar3.g(true);
                            weaVar3.e();
                            weaVar3.O.a(weaVar3);
                        }
                        nea neaVar3 = weaVar3.f;
                        if (neaVar3 != null) {
                            neaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!weaVar.P.a) {
            i3 = 2131231932;
        } else {
            i3 = 2131231931;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, wi6.M0(2131744843, null), false, weaVar.s);
        if (weaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final nea b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nea neaVar = this.b;
                switch (b) {
                    case 0:
                        wea weaVar2 = neaVar.c.y;
                        kea keaVar = weaVar2.P;
                        if (!keaVar.a) {
                            kea keaVar2 = weaVar2.N;
                            if (keaVar2 != null) {
                                keaVar.a = true;
                                keaVar2.a = true;
                            } else {
                                keaVar.a = true;
                            }
                            weaVar2.g(true);
                            weaVar2.e();
                            weaVar2.O.a(weaVar2);
                        }
                        nea neaVar2 = weaVar2.f;
                        if (neaVar2 != null) {
                            neaVar2.a();
                            return;
                        }
                        return;
                    default:
                        wea weaVar3 = neaVar.c.y;
                        kea keaVar3 = weaVar3.P;
                        if (keaVar3.a) {
                            kea keaVar4 = weaVar3.N;
                            if (keaVar4 != null) {
                                keaVar3.a = false;
                                keaVar4.a = false;
                            } else {
                                keaVar3.a = false;
                            }
                            weaVar3.g(true);
                            weaVar3.e();
                            weaVar3.O.a(weaVar3);
                        }
                        nea neaVar3 = weaVar3.f;
                        if (neaVar3 != null) {
                            neaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(p0c.B8, weaVar.s, oeaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, o6f.o(-1, 8));
        if (z) {
            i4 = 2131743980;
        } else {
            i4 = 2131743923;
        }
        String M0 = wi6.M0(i4, null);
        n83 n83Var = weaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        r1c.X(textView, p0c.d5, n83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, o6f.o(-1, -2));
    }
}
