package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.SessionsActivity;
public final class uta extends to9 {
    public final Context c;
    public final SessionsActivity d;

    public uta(SessionsActivity sessionsActivity, Context context) {
        this.d = sessionsActivity;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i;
        int i2;
        int b = vp9Var.b();
        SessionsActivity sessionsActivity = this.d;
        i = sessionsActivity.terminateAllSessionsRow;
        if (b != i) {
            if (b < sessionsActivity.N || b >= sessionsActivity.O) {
                if (b < sessionsActivity.P || b >= sessionsActivity.Q) {
                    if ((b < sessionsActivity.J || b >= sessionsActivity.K) && b != sessionsActivity.y) {
                        i2 = sessionsActivity.ttlRow;
                        if (b != i2) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.V;
    }

    @Override
    public final long c(int i) {
        int i2;
        int i3;
        int hash;
        SessionsActivity sessionsActivity = this.d;
        i2 = sessionsActivity.terminateAllSessionsRow;
        if (i == i2) {
            hash = Objects.hash(0, 0);
        } else if (i == sessionsActivity.H) {
            hash = Objects.hash(0, 1);
        } else if (i == sessionsActivity.R) {
            hash = Objects.hash(0, 2);
        } else if (i == sessionsActivity.L) {
            hash = Objects.hash(0, 3);
        } else if (i == sessionsActivity.U) {
            hash = Objects.hash(0, 4);
        } else if (i == sessionsActivity.X) {
            hash = Objects.hash(0, 5);
        } else if (i == sessionsActivity.S) {
            hash = Objects.hash(0, 6);
        } else if (i == sessionsActivity.x) {
            hash = Objects.hash(0, 7);
        } else if (i == sessionsActivity.M) {
            hash = Objects.hash(0, 8);
        } else if (i == sessionsActivity.I) {
            hash = Objects.hash(0, 9);
        } else if (i == sessionsActivity.W) {
            hash = Objects.hash(0, 10);
        } else if (i == sessionsActivity.y) {
            hash = Objects.hash(0, 11);
        } else {
            int i4 = sessionsActivity.N;
            if (i >= i4 && i < sessionsActivity.O) {
                TLObject tLObject = (TLObject) sessionsActivity.d.get(i - i4);
                if (tLObject instanceof TLRPC.TL_authorization) {
                    hash = Objects.hash(1, Long.valueOf(((TLRPC.TL_authorization) tLObject).hash));
                } else {
                    if (tLObject instanceof TLRPC.TL_webAuthorization) {
                        hash = Objects.hash(1, Long.valueOf(((TLRPC.TL_webAuthorization) tLObject).hash));
                    }
                    hash = Objects.hash(0, -1);
                }
            } else {
                int i5 = sessionsActivity.P;
                if (i >= i5 && i < sessionsActivity.Q) {
                    hash = Objects.hash(3, Long.valueOf(((TL_account.TL_connectedBot) sessionsActivity.f.get(i - i5)).bot_id));
                } else {
                    int i6 = sessionsActivity.J;
                    if (i >= i6 && i < sessionsActivity.K) {
                        TLObject tLObject2 = (TLObject) sessionsActivity.e.get(i - i6);
                        if (tLObject2 instanceof TLRPC.TL_authorization) {
                            hash = Objects.hash(2, Long.valueOf(((TLRPC.TL_authorization) tLObject2).hash));
                        } else {
                            if (tLObject2 instanceof TLRPC.TL_webAuthorization) {
                                hash = Objects.hash(2, Long.valueOf(((TLRPC.TL_webAuthorization) tLObject2).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    } else if (i != sessionsActivity.T) {
                        i3 = sessionsActivity.ttlRow;
                        if (i == i3) {
                            hash = Objects.hash(0, 13);
                        }
                        hash = Objects.hash(0, -1);
                    } else {
                        hash = Objects.hash(0, 12);
                    }
                }
            }
        }
        return hash;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.d;
        i2 = sessionsActivity.terminateAllSessionsRow;
        if (i != i2) {
            if (i != sessionsActivity.H && i != sessionsActivity.R && i != sessionsActivity.L && i != sessionsActivity.U && i != sessionsActivity.X && i != sessionsActivity.S) {
                if (i != sessionsActivity.x && i != sessionsActivity.M && i != sessionsActivity.I && i != sessionsActivity.W) {
                    if (i != sessionsActivity.y) {
                        if (i < sessionsActivity.N || i >= sessionsActivity.O) {
                            if (i < sessionsActivity.P || i >= sessionsActivity.Q) {
                                if (i < sessionsActivity.J || i >= sessionsActivity.K) {
                                    if (i != sessionsActivity.T) {
                                        i3 = sessionsActivity.ttlRow;
                                        if (i == i3) {
                                            return 6;
                                        }
                                        return 0;
                                    }
                                    return 5;
                                }
                                return 4;
                            }
                            return 4;
                        }
                        return 4;
                    }
                    return 4;
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        String G;
        int i3 = vp9Var.f;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 5) {
                        View view = vp9Var.a;
                        if (i3 != 6) {
                            csa csaVar = (csa) view;
                            SessionsActivity sessionsActivity = this.d;
                            if (i == sessionsActivity.y) {
                                TLRPC.TL_authorization tL_authorization = sessionsActivity.h;
                                if (tL_authorization == null) {
                                    tL_authorization = new TLRPC.TL_authorization();
                                    tL_authorization.flags = 1;
                                    tL_authorization.current = true;
                                    tL_authorization.platform = "Android";
                                    tL_authorization.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                                    StringBuilder sb = new StringBuilder("SDK ");
                                    sb.append(Build.VERSION.SDK_INT);
                                    tL_authorization.system_version = sb.toString();
                                    tL_authorization.app_name = "Telegram Android";
                                    tL_authorization.app_version = "";
                                    try {
                                        PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                                        tL_authorization.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                                        boolean z2 = g41.a;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(tL_authorization.app_version);
                                        sb2.append(" beta");
                                        tL_authorization.app_version = sb2.toString();
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    tL_authorization.country = "";
                                    tL_authorization.region = "";
                                    tL_authorization.ip = "";
                                }
                                if (!this.d.d.isEmpty() || !this.d.e.isEmpty() || this.d.T != -1) {
                                    z = true;
                                }
                                csaVar.c(tL_authorization, z);
                                return;
                            }
                            int i4 = sessionsActivity.N;
                            if (i >= i4 && i < sessionsActivity.O) {
                                TLObject tLObject = (TLObject) sessionsActivity.d.get(i - i4);
                                if (i != this.d.O - 1) {
                                    z = true;
                                }
                                csaVar.c(tLObject, z);
                                return;
                            }
                            int i5 = sessionsActivity.P;
                            if (i >= i5 && i < sessionsActivity.Q) {
                                int i6 = i - i5;
                                ArrayList arrayList = sessionsActivity.f;
                                if (arrayList != null && i6 >= 0 && i6 < arrayList.size()) {
                                    TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d.f.get(i6);
                                    SessionsActivity sessionsActivity2 = this.d;
                                    if (i != sessionsActivity2.Q - 1 && i != sessionsActivity2.O - 1) {
                                        z = true;
                                    }
                                    csaVar.c(tL_connectedBot, z);
                                    return;
                                }
                                return;
                            }
                            int i7 = sessionsActivity.J;
                            if (i >= i7 && i < sessionsActivity.K) {
                                TLObject tLObject2 = (TLObject) sessionsActivity.e.get(i - i7);
                                if (i != this.d.K - 1) {
                                    z = true;
                                }
                                csaVar.c(tLObject2, z);
                                return;
                            }
                            return;
                        }
                        b7c b7cVar = (b7c) view;
                        int i8 = this.d.s;
                        if (i8 > 30 && i8 <= 183) {
                            G = xo6.G(i8 / 30, "Months", new Object[0]);
                        } else if (i8 == 365) {
                            G = xo6.G(i8 / 365, "Years", new Object[0]);
                        } else {
                            G = xo6.G(i8 / 7, "Weeks", new Object[0]);
                        }
                        b7cVar.c(xo6.M0(2131748911, null), G, true, false);
                        return;
                    }
                    return;
                }
                xr5 xr5Var = (xr5) vp9Var.a;
                SessionsActivity sessionsActivity3 = this.d;
                if (i == sessionsActivity3.x) {
                    xr5Var.setText(xo6.M0(2131751616, null));
                    return;
                } else if (i == sessionsActivity3.M) {
                    if (!sessionsActivity3.w) {
                        xr5Var.setText(xo6.M0(2131747328, null));
                        return;
                    } else {
                        xr5Var.setText(xo6.M0(2131747325, null));
                        return;
                    }
                } else if (i == sessionsActivity3.I) {
                    xr5Var.setText(xo6.M0(2131748375, null));
                    return;
                } else if (i == sessionsActivity3.W) {
                    xr5Var.setText(xo6.M0(2131743652, null));
                    return;
                } else {
                    return;
                }
            }
            s5c s5cVar = (s5c) vp9Var.a;
            s5cVar.setFixedSize(0);
            SessionsActivity sessionsActivity4 = this.d;
            if (i == sessionsActivity4.H) {
                if (!sessionsActivity4.w) {
                    s5cVar.setText(xo6.M0(2131751997, null));
                    return;
                } else {
                    s5cVar.setText(xo6.M0(2131751996, null));
                    return;
                }
            } else if (i == sessionsActivity4.R) {
                if (!sessionsActivity4.w) {
                    if (sessionsActivity4.d.isEmpty()) {
                        s5cVar.setText("");
                        return;
                    } else {
                        s5cVar.setText(xo6.M0(2131745107, null));
                        return;
                    }
                }
                s5cVar.setText(xo6.M0(2131743649, null));
                return;
            } else if (i == sessionsActivity4.L) {
                s5cVar.setText(xo6.M0(2131748374, null));
                return;
            } else if (i == sessionsActivity4.U || i == sessionsActivity4.X || i == sessionsActivity4.S) {
                s5cVar.setText("");
                s5cVar.setFixedSize(12);
                return;
            } else {
                return;
            }
        }
        c5c c5cVar = (c5c) vp9Var.a;
        i2 = this.d.terminateAllSessionsRow;
        if (i == i2) {
            int i9 = l8c.j7;
            c5cVar.g(i9, i9);
            c5cVar.setTag(Integer.valueOf(i9));
            if (!this.d.w) {
                c5cVar.o(2131232083, xo6.M0(2131743654, null), false);
            } else {
                c5cVar.o(2131232083, xo6.M0(2131743653, null), false);
            }
        } else if (i == this.d.T) {
            int i10 = l8c.k6;
            c5cVar.g(i10, i10);
            c5cVar.setTag(Integer.valueOf(i10));
            c5cVar.o(2131232335, xo6.M0(2131753848, null), !this.d.d.isEmpty());
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f;
        int i9;
        float f2;
        int i10;
        float f3;
        int i11;
        int i12;
        float f4;
        int i13;
        float f5;
        int i14;
        int i15;
        int i16;
        int i17;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    SessionsActivity sessionsActivity = this.d;
                    if (i != 5) {
                        if (i != 6) {
                            boolean z = sessionsActivity.w;
                            ?? frameLayout2 = new FrameLayout(context);
                            frameLayout2.s = new io((View) frameLayout2);
                            frameLayout2.x = hwc.w0;
                            LinearLayout linearLayout = new LinearLayout(context);
                            frameLayout2.w = linearLayout;
                            int i18 = 0;
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            frameLayout2.a = z;
                            int i19 = 72;
                            int i20 = 15;
                            int i21 = 21;
                            int i22 = 3;
                            if (z) {
                                boolean z2 = xo6.a0;
                                if (z2) {
                                    i14 = 5;
                                } else {
                                    i14 = 3;
                                }
                                int i23 = i14 | 48;
                                if (z2) {
                                    i15 = 15;
                                } else {
                                    i15 = 49;
                                }
                                float f6 = i15;
                                if (z2) {
                                    i20 = 49;
                                }
                                frameLayout2.addView(linearLayout, mgf.d(-1, 30.0f, i23, f6, 11.0f, i20, 0.0f));
                                le0 le0Var = new le0((h8c) null);
                                frameLayout2.n = le0Var;
                                le0Var.s(cn.M(10.0f));
                                yg0 yg0Var = new yg0(context);
                                frameLayout2.h = yg0Var;
                                yg0Var.setRoundRadius(cn.M(10.0f));
                                boolean z3 = xo6.a0;
                                if (z3) {
                                    i16 = 5;
                                } else {
                                    i16 = 3;
                                }
                                int i24 = i16 | 48;
                                if (z3) {
                                    i17 = 0;
                                } else {
                                    i17 = 21;
                                }
                                float f7 = i17;
                                if (z3) {
                                    i18 = 21;
                                }
                                frameLayout2.addView(yg0Var, mgf.d(20, 20.0f, i24, f7, 13.0f, i18, 0.0f));
                            } else {
                                yg0 yg0Var2 = new yg0(context);
                                frameLayout2.f = yg0Var2;
                                yg0Var2.setRoundRadius(cn.M(10.0f));
                                boolean z4 = xo6.a0;
                                if (z4) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                int i25 = i2 | 48;
                                if (z4) {
                                    i3 = 0;
                                } else {
                                    i3 = 16;
                                }
                                float f8 = i3;
                                if (z4) {
                                    i4 = 16;
                                } else {
                                    i4 = 0;
                                }
                                frameLayout2.addView(yg0Var2, mgf.d(42, 42.0f, i25, f8, 9.0f, i4, 0.0f));
                                frameLayout2.n = new le0((h8c) null);
                                yg0 yg0Var3 = new yg0(context);
                                frameLayout2.h = yg0Var3;
                                yg0Var3.setRoundRadius(cn.M(10.0f));
                                boolean z5 = xo6.a0;
                                if (z5) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                int i26 = i5 | 48;
                                if (z5) {
                                    i6 = 0;
                                } else {
                                    i6 = 16;
                                }
                                float f9 = i6;
                                if (z5) {
                                    i18 = 16;
                                }
                                frameLayout2.addView(yg0Var3, mgf.d(42, 42.0f, i26, f9, 9.0f, i18, 0.0f));
                                boolean z6 = xo6.a0;
                                if (z6) {
                                    i7 = 5;
                                } else {
                                    i7 = 3;
                                }
                                int i27 = i7 | 48;
                                if (z6) {
                                    i8 = 15;
                                } else {
                                    i8 = 72;
                                }
                                float f10 = i8;
                                if (z6) {
                                    i20 = 72;
                                }
                                frameLayout2.addView(linearLayout, mgf.d(-1, 30.0f, i27, f10, 6.333f, i20, 0.0f));
                            }
                            TextView textView = new TextView(context);
                            frameLayout2.b = textView;
                            int i28 = l8c.A6;
                            n9c.X(textView, i28, null);
                            if (!z) {
                                f = 15.0f;
                            } else {
                                f = 16.0f;
                            }
                            textView.setTextSize(1, f);
                            textView.setLines(1);
                            textView.setTypeface(cn.o());
                            textView.setMaxLines(1);
                            textView.setSingleLine(true);
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView.setEllipsize(truncateAt);
                            if (xo6.a0) {
                                i9 = 5;
                            } else {
                                i9 = 3;
                            }
                            textView.setGravity(i9 | 48);
                            TextView textView2 = new TextView(context);
                            frameLayout2.c = textView2;
                            float f11 = 13.0f;
                            if (!z) {
                                f2 = 12.0f;
                            } else {
                                f2 = 13.0f;
                            }
                            textView2.setTextSize(1, f2);
                            if (xo6.a0) {
                                i10 = 3;
                            } else {
                                i10 = 5;
                            }
                            textView2.setGravity(i10 | 48);
                            if (xo6.a0) {
                                linearLayout.addView(textView2, mgf.t(-2, -1, 51, 0, 2, 0, 0));
                                linearLayout.addView(textView, mgf.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                            } else {
                                linearLayout.addView(textView, mgf.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                                linearLayout.addView(textView2, mgf.t(-2, -1, 53, 0, 2, 0, 0));
                            }
                            if (xo6.a0) {
                                if (z) {
                                    i19 = 21;
                                }
                            } else {
                                if (z) {
                                    i19 = 21;
                                }
                                i21 = i19;
                                i19 = 21;
                            }
                            TextView textView3 = new TextView(context);
                            frameLayout2.d = textView3;
                            n9c.X(textView3, i28, null);
                            if (!z) {
                                f3 = 13.0f;
                            } else {
                                f3 = 14.0f;
                            }
                            j19.x(textView3, 1, f3, 1, 1);
                            textView3.setSingleLine(true);
                            textView3.setEllipsize(truncateAt);
                            if (xo6.a0) {
                                i11 = 5;
                            } else {
                                i11 = 3;
                            }
                            textView3.setGravity(i11 | 48);
                            if (xo6.a0) {
                                i12 = 5;
                            } else {
                                i12 = 3;
                            }
                            int i29 = i12 | 48;
                            float f12 = i21;
                            if (!z) {
                                f4 = 28.0f;
                            } else {
                                f4 = 36.0f;
                            }
                            float f13 = i19;
                            frameLayout2.addView(textView3, mgf.d(-1, -2.0f, i29, f12, f4, f13, 0.0f));
                            TextView textView4 = new TextView(context);
                            frameLayout2.e = textView4;
                            n9c.X(textView4, l8c.u6, null);
                            if (z) {
                                f11 = 14.0f;
                            }
                            j19.x(textView4, 1, f11, 1, 1);
                            textView4.setSingleLine(true);
                            textView4.setEllipsize(truncateAt);
                            if (xo6.a0) {
                                i13 = 5;
                            } else {
                                i13 = 3;
                            }
                            textView4.setGravity(i13 | 48);
                            if (xo6.a0) {
                                i22 = 5;
                            }
                            int i30 = i22 | 48;
                            if (!z) {
                                f5 = 46.0f;
                            } else {
                                f5 = 59.0f;
                            }
                            frameLayout2.addView(textView4, mgf.d(-1, -2.0f, i30, f12, f5, f13, 0.0f));
                            frameLayout = frameLayout2;
                        } else {
                            frameLayout = new b7c(context);
                        }
                    } else {
                        frameLayout = new vta(sessionsActivity, context);
                    }
                } else {
                    frameLayout = new xr5(context);
                }
            } else {
                frameLayout = new s5c(context);
            }
        } else {
            frameLayout = new c5c(context);
        }
        return new vp9(frameLayout);
    }
}
