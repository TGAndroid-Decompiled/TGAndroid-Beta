package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class ek {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ee A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder V2 = cm.V2(on6.M0(2131746910, null));
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = V2;
        int i = j6c.F5;
        alertDialog$Builder.l(2131624139, 72, j6c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(on6.M0(2131746906, null), new kf(activity, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131751731, null), null);
        return eeVar;
    }

    public static ee B(Activity activity, boolean z, TLRPC.User user, lr7 lr7Var, f6c f6cVar) {
        int i;
        int i2;
        int v0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {on6.M0(2131745215, null), on6.M0(2131745214, null), on6.M0(2131745213, null), on6.M0(2131745212, null)};
        LinearLayout m = nk4.m(activity, 1);
        m.setPadding(0, 0, 0, cm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(on6.M0(2131748526, null));
        } else if (user != null) {
            textView.setText(on6.a0(null, null, 2131748523, muc.k(user, true)));
        } else {
            textView.setText(on6.M0(2131748524, null));
        }
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (on6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        m.addView(textView, zdf.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            ji9 ji9Var = new ji9(activity, f6cVar);
            ji9Var.d = (byte) 42;
            ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            ji9Var.setTag(Integer.valueOf(i5));
            a(ji9Var, j6c.a7, j6c.y5, f6cVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            ji9Var.b(str, z2);
            m.addView(ji9Var);
            ji9Var.setOnClickListener(new ig(iArr, m));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        ee eeVar = alertDialog$Builder.a;
        if (z) {
            eeVar.V = on6.M0(2131748525, null);
        } else {
            int i6 = j6c.F5;
            if (f6cVar != null) {
                v0 = f6cVar.f(i6);
            } else {
                v0 = j6c.v0(null, i6, false);
            }
            eeVar.f0 = new yva(activity, 0);
            eeVar.g0 = v0;
            eeVar.h0 = -1;
            if (f6cVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(on6.M0(2131745057, null), new n(iArr, lr7Var, (byte) 7));
        alertDialog$Builder.h(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static jz0 C(final long j, final long j2, final f6c f6cVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        jz0 i = wz8.i(eVar.getParentActivity(), false, 1, f6cVar);
        i.R = on6.M0(2131747530, null);
        i.S = true;
        CharSequence[] charSequenceArr = {on6.a0("MuteFor", null, 2131747987, on6.G(1, "Hours", new Object[0])), on6.a0("MuteFor", null, 2131747987, on6.G(8, "Hours", new Object[0])), on6.a0("MuteFor", null, 2131747987, on6.G(2, "Days", new Object[0])), on6.M0(2131747988, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                t38.n(ztc.w0).T(j, i3, j2);
                e eVar2 = eVar;
                if (d51.a(eVar2)) {
                    d51.z(eVar2, i3, 0, f6cVar).j();
                }
            }
        };
        i.O = charSequenceArr;
        i.N = onClickListener;
        return i;
    }

    public static void D(Context context, f6c f6cVar, ck ckVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = j6c.d5;
        if (f6cVar != null) {
            v0 = f6cVar.f(i);
            v02 = f6cVar.f(j6c.b5);
            f6cVar.f(j6c.sj);
            f6cVar.f(j6c.wj);
            f6cVar.f(j6c.y8);
            f6cVar.f(j6c.A8);
            f6cVar.f(j6c.c6);
            v03 = f6cVar.f(j6c.Bi);
            v04 = f6cVar.f(j6c.xi);
            v05 = f6cVar.f(j6c.zi);
        } else {
            v0 = j6c.v0(null, i, false);
            v02 = j6c.v0(null, j6c.b5, false);
            j6c.v0(null, j6c.sj, false);
            j6c.v0(null, j6c.wj, false);
            j6c.v0(null, j6c.y8, false);
            j6c.v0(null, j6c.A8, false);
            j6c.v0(null, j6c.c6, false);
            v03 = j6c.v0(null, j6c.Bi, false);
            v04 = j6c.v0(null, j6c.xi, false);
            v05 = j6c.v0(null, j6c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        sud sudVar = new sud(context, f6cVar);
        Object obj = sudVar.b;
        ((jz0) obj).x0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        rj rjVar = new rj(context, f6cVar, iArr);
        rjVar.setMinValue(0);
        rjVar.setMaxValue(20);
        rjVar.setTextColor(v0);
        rjVar.setValue(0);
        rjVar.setFormatter(new kh(iArr, (byte) 1));
        mj mjVar = new mj(context, rjVar, (byte) 1);
        mjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mjVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131747985, null));
        textView.setTextColor(v0);
        xv2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mjVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(rjVar, zdf.l(1.0f, 0, 270));
        rjVar.setOnValueChangedListener(new wg((byte) 19));
        acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cm.o());
        int M = cm.M(8.0f);
        acVar.setBackgroundDrawable(j6c.g0(M, M, M, M, i2, i3, i3));
        acVar.setText(on6.M0(2131753852, null));
        mjVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new xg(iArr, rjVar, ckVar, sudVar, (byte) 2));
        jz0 jz0Var = (jz0) obj;
        jz0Var.Q = mjVar;
        jz0Var.show();
        jz0Var.n0(v02);
        jz0Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        HashMap hashMap = new HashMap();
        int i = j6c.F5;
        hashMap.put("info1", Integer.valueOf(j6c.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(j6c.v0(null, i, false)));
        alertDialog$Builder.l(2131624127, 52, j6c.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        eeVar.a0 = true;
        alertDialog$Builder.j(on6.M0(2131752000, null), null);
        eeVar.X = str2;
        return alertDialog$Builder;
    }

    public static ee F(Activity activity, long j, final long j2, int i, final Runnable runnable, f6c f6cVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ep7.s1(ztc.w0).c4;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{on6.M0(2131747486, null), on6.M0(2131747488, null), on6.M0(2131747487, null), on6.M0(2131747489, null), on6.M0(2131747485, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = on6.M0(2131747488, null);
                charSequenceArr2[1] = on6.M0(2131747487, null);
                charSequenceArr2[c] = on6.M0(2131747489, null);
                charSequenceArr2[3] = on6.M0(2131747485, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = on6.M0(2131747488, null);
            charSequenceArr22[1] = on6.M0(2131747487, null);
            charSequenceArr22[c] = on6.M0(2131747489, null);
            charSequenceArr22[3] = on6.M0(2131747485, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = nk4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, f6cVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            ji9 ji9Var = new ji9(activity, f6cVar);
            ji9Var.setPadding(cm.M(4.0f), i7, cm.M(4.0f), i7);
            ji9Var.setTag(Integer.valueOf(i8));
            a(ji9Var, j6c.a7, j6c.y5, f6cVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            ji9Var.b(charSequence, z);
            m.addView(ji9Var);
            ji9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i11 = iArr2[0];
                        if (i11 == 0) {
                            i10 = 3;
                        } else if (i11 == 1) {
                            i10 = 4;
                        } else if (i11 == 2) {
                            i10 = 5;
                        } else if (i11 != 3) {
                            i10 = 1;
                        }
                        edit.putInt("priority_" + j4, i10);
                        t38.n(ztc.w0).f(j4, j2);
                    } else {
                        int i12 = iArr2[0];
                        if (i12 == 0) {
                            i9 = 4;
                        } else if (i12 == 1) {
                            i9 = 5;
                        } else if (i12 == 2) {
                            i9 = 0;
                        } else {
                            i9 = 1;
                        }
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        t38.n(ztc.w0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = on6.M0(2131747512, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static void G(int i, long j, y93 y93Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ih ihVar = new ih(i, j, y93Var, context, photo);
            jz0 jz0Var = new jz0(1, (f6c) y93Var, context, true);
            jz0Var.D();
            jz0Var.R = on6.M0(2131745816, null);
            jz0Var.S = true;
            jh jhVar = new jh(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, y93Var, ihVar, (byte) 0);
            jz0Var.O = new CharSequence[]{on6.M0(2131745825, null), on6.M0(2131745831, null), on6.M0(2131745824, null), on6.M0(2131745833, null), on6.M0(2131745830, null), on6.M0(2131745828, null), on6.M0(2131745827, null), on6.M0(2131745829, null)};
            jz0Var.P = new int[]{2131232109, 2131232349, 2131232352, 2131232082, 2131232348, 2131232351, 2131232353, 2131232350};
            jz0Var.N = jhVar;
            jz0Var.show();
        }
    }

    public static sud H(final Context context, final long j, long j2, int i, boolean z, final ck ckVar, Runnable runnable, bk bkVar, f6c f6cVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        vi viVar;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        tl7 tl7Var;
        int[] iArr2;
        final yi yiVar;
        t7 t7Var2;
        int i2;
        View view;
        int i3;
        String[] strArr2;
        bi9 bi9Var;
        tl7 tl7Var2;
        ?? r4;
        int i4;
        final jz0 jz0Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = ztc.h(ztc.w0).e();
        final sud sudVar = new sud(context, f6cVar);
        Object obj2 = sudVar.b;
        ((jz0) obj2).x0 = false;
        final s48 s48Var = new s48(context, f6cVar);
        int i5 = bkVar.a;
        int i6 = bkVar.c;
        int i7 = bkVar.b;
        s48Var.setTextColor(i5);
        s48Var.setTextOffset(cm.M(10.0f));
        s48Var.setItemCount(5);
        final ?? s48Var2 = new s48(context, f6cVar);
        s48Var2.setWrapSelectorWheel(true);
        s48Var2.setAllItemsCount(24);
        s48Var2.setItemCount(5);
        s48Var2.setTextColor(i5);
        s48Var2.setTextOffset(-cm.M(10.0f));
        final ?? s48Var3 = new s48(context, f6cVar);
        s48Var3.setWrapSelectorWheel(true);
        s48Var3.setAllItemsCount(60);
        s48Var3.setItemCount(5);
        s48Var3.setTextColor(i5);
        s48Var3.setTextOffset(-cm.M(34.0f));
        ViewGroup frameLayout2 = new FrameLayout(context);
        vi viVar2 = new vi(context, s48Var, s48Var2, s48Var3, (byte) 1);
        viVar2.setClipToPadding(false);
        viVar2.setClipChildren(false);
        viVar2.setOrientation(1);
        frameLayout2.addView(viVar2, zdf.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        viVar2.addView(frameLayout4, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(on6.M0(2131745112, null));
        } else {
            r22 = 0;
            textView.setText(on6.M0(2131745463, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        frameLayout4.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!gl3.D(j) || j == e || (X1 = ep7.s1(ztc.w0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            viVar = viVar2;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = muc.k(X1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            viewGroup = frameLayout2;
            obj = obj2;
            frameLayout = frameLayout3;
            viVar = viVar2;
            c = 2;
            zArr = zArr2;
            j3 = e;
            ViewGroup viewGroup3 = frameLayout4;
            t7Var = new t7(context, null, 0, bkVar.a, false, f6cVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(2131231252);
            t7Var.setBackground(j6c.c0(i6, 1, -1));
            viewGroup3.addView(t7Var, zdf.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, on6.a0(null, null, 2131745454, str));
            t7Var.setContentDescription(on6.M0(2131754834, null));
            viewGroup2 = viewGroup3;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, bkVar, (byte) 13));
            t7Var.setDelegate(new df(ckVar, zArr, sudVar, (byte) 0));
        }
        ?? imageView = new ImageView(context2);
        bi9 bi9Var2 = new bi9(2131624128, cm.M(24.0f), cm.M(24.0f), true, null);
        bi9Var2.F(true);
        bi9Var2.h = true;
        bi9Var2.start();
        bi9Var2.I(40);
        bi9Var2.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(bi9Var2);
        imageView.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(j6c.c0(i6, 1, -1));
        viewGroup2.addView(imageView, zdf.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(s48Var, zdf.l(0.5f, 0, 270));
        s48Var.setMinValue(0);
        s48Var.setMaxValue(365);
        s48Var.setWrapSelectorWheel(false);
        s48Var.setFormatter(new pd3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        q48 q48Var = new q48() {
            @Override
            public final void h(s48 s48Var4, int i8) {
                int i9;
                if (j4 == j) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                ek.g(ac.this, null, 0L, 0L, i9, s48Var, s48Var2, s48Var3);
            }
        };
        s48Var.setOnValueChangedListener(q48Var);
        s48Var2.setMinValue(0);
        s48Var2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(s48Var2, zdf.l(0.2f, 0, 270));
        s48Var2.setFormatter(new pd3((byte) 21));
        s48Var2.setOnValueChangedListener(q48Var);
        s48Var3.setMinValue(0);
        s48Var3.setMaxValue(59);
        s48Var3.setValue(0);
        s48Var3.setFormatter(new pd3((byte) 22));
        linearLayout.addView(s48Var3, zdf.l(0.3f, 0, 270));
        s48Var3.setOnValueChangedListener(q48Var);
        if (j2 <= 0 || j2 == 2147483646) {
            calendar = calendar2;
        } else {
            long j5 = 1000 * j2;
            calendar = calendar2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                s48Var3.setValue(calendar.get(12));
                s48Var2.setValue(calendar.get(11));
                s48Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, s48Var, s48Var2, s48Var3);
        if (ConnectionsManager.getInstance(ztc.w0).isTestBackend()) {
            iArr = new int[10];
            iArr[0] = 0;
            iArr[1] = 60;
            iArr[c2] = 300;
            iArr[3] = 86400;
            iArr[4] = 604800;
            iArr[5] = 1209600;
            iArr[6] = 2592000;
            iArr[7] = 7862400;
            iArr[8] = 15724800;
            iArr[9] = 31536000;
            strArr = new String[10];
            strArr[0] = on6.M0(2131748182, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = on6.M0(2131748184, null);
            strArr[4] = on6.M0(2131748181, null);
            strArr[5] = on6.M0(2131748185, null);
            strArr[6] = on6.M0(2131748183, null);
            strArr[7] = on6.M0(2131748187, null);
            strArr[8] = on6.M0(2131748186, null);
            strArr[9] = on6.M0(2131748180, null);
            tl7Var = null;
        } else {
            iArr = new int[8];
            iArr[0] = 0;
            iArr[1] = 86400;
            iArr[c2] = 604800;
            iArr[3] = 1209600;
            iArr[4] = 2592000;
            iArr[5] = 7862400;
            iArr[6] = 15724800;
            iArr[7] = 31536000;
            strArr = new String[8];
            tl7Var = null;
            strArr[0] = on6.M0(2131748182, null);
            strArr[1] = on6.M0(2131748184, null);
            strArr[c2] = on6.M0(2131748181, null);
            strArr[3] = on6.M0(2131748185, null);
            strArr[4] = on6.M0(2131748183, null);
            strArr[5] = on6.M0(2131748187, null);
            strArr[6] = on6.M0(2131748186, null);
            strArr[7] = on6.M0(2131748180, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            yiVar = s48Var2;
            t7Var2 = t7Var3;
            i2 = i7;
            view = imageView;
            i3 = 0;
            strArr2 = strArr3;
            bi9Var = bi9Var2;
            tl7Var2 = tl7Var;
            r4 = tl7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = j6c.s(i2, j6c.p1(0.075f, i5));
            int[] iArr4 = iArr;
            int p1 = j6c.p1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
            int M = cm.M(14.0f);
            int s2 = j6c.s(s, p1);
            textView2.setBackground(j6c.g0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            yiVar = s48Var2;
            i3 = 0;
            t7Var2 = t7Var3;
            view = imageView;
            bi9Var = bi9Var2;
            tl7Var2 = new tl7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            tl7Var2.run();
            frameLayout5.addView(textView2, zdf.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            viVar.addView(frameLayout5, zdf.o(-1, -2));
            tl7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(cm.M(34.0f), i3, cm.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(bkVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cm.o());
        int i8 = bkVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(b6c.e(i8, fArr));
        viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i10;
                zArr4[0] = false;
                if (j4 == j) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                s48 s48Var4 = s48Var;
                yi yiVar2 = yiVar;
                zi ziVar = s48Var3;
                boolean g = ek.g(null, null, 0L, 0L, i10, s48Var4, yiVar2, ziVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, s48Var4.getValue());
                calendar4.set(11, yiVar2.getValue());
                calendar4.set(12, ziVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z3 = zArr3[0];
                ckVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z3);
                ((jz0) sudVar.b).z0.run();
            }
        });
        jz0 jz0Var2 = (jz0) obj3;
        jz0Var2.Q = viewGroup;
        jz0Var2.show();
        jz0Var2.setOnDismissListener(new rg(runnable, zArr4));
        jz0Var2.n0(i9);
        jz0Var2.E(i9);
        if (tl7Var != null) {
            i4 = 1;
            jz0Var = jz0Var2;
            tl7Var.setOnClickListener(new th(frameLayout, f6cVar, jz0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, tl7Var2));
        } else {
            i4 = 1;
            jz0Var = jz0Var2;
        }
        final pr5[] pr5VarArr = new pr5[i4];
        final t7 t7Var4 = t7Var2;
        final bi9 bi9Var3 = bi9Var;
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i10;
                String M0;
                int i11;
                int i12;
                int i13;
                int i14;
                boolean[] zArr5 = zArr3;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                bi9 bi9Var4 = bi9Var3;
                int i15 = bi9Var4.e0;
                if (!z3) {
                    if (i15 >= 40) {
                        bi9Var4.I(0);
                    }
                    bi9Var4.L(40);
                    bi9Var4.start();
                } else {
                    if (i15 < 40) {
                        bi9Var4.I(40);
                    }
                    bi9Var4.L(80);
                    bi9Var4.start();
                }
                pr5[] pr5VarArr2 = pr5VarArr;
                pr5 pr5Var = pr5VarArr2[0];
                if (pr5Var != null) {
                    pr5Var.f(true);
                    pr5VarArr2[0] = null;
                }
                ep7 s1 = ep7.s1(ztc.w0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(-j6));
                pr5 pr5Var2 = new pr5(context, 3);
                pr5VarArr2[0] = pr5Var2;
                pr5Var2.t();
                pr5Var2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                pr5Var2.s(20.0f);
                pr5Var2.u(cm.M(12.0f), cm.M(4.0f), j6c.p1(0.25f, -16777216));
                if (dg2.V(M02)) {
                    if (zArr5[0]) {
                        i14 = 2131745458;
                    } else {
                        i14 = 2131745462;
                    }
                    M0 = on6.M0(i14, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr5[0]) {
                            i12 = 2131745455;
                        } else {
                            i12 = 2131745459;
                        }
                        M0 = on6.M0(i12, null);
                    } else {
                        if (zArr5[0]) {
                            i11 = 2131745457;
                        } else {
                            i11 = 2131745461;
                        }
                        M0 = on6.a0(null, null, i11, muc.l(X12));
                    }
                } else {
                    if (zArr5[0]) {
                        i10 = 2131745456;
                    } else {
                        i10 = 2131745460;
                    }
                    M0 = on6.M0(i10, null);
                }
                pr5Var2.v(M0);
                pr5Var2.d = 5000L;
                if (t7Var4 != null) {
                    i13 = 42;
                } else {
                    i13 = -8;
                }
                pr5Var2.p(1.0f, -(i13 + 20));
                pr5Var2.u0 = new ph(pr5Var2, (byte) 0);
                jz0 jz0Var3 = jz0Var;
                jz0Var3.b.setClipToPadding(false);
                jz0Var3.b.setClipChildren(false);
                jz0Var3.b.addView(pr5Var2, zdf.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                pr5Var2.x();
            }
        });
        return sudVar;
    }

    public static sud I(Context context, long j, ck ckVar, f6c f6cVar) {
        return H(context, j, -1L, 0, false, ckVar, null, new bk(f6cVar), f6cVar);
    }

    public static void J(Context context, long j, ck ckVar) {
        H(context, j, -1L, 0, false, ckVar, null, new bk(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, f6c f6cVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        if (str == null) {
            str = on6.M0(2131689472, null);
        }
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(str3, new pe(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ee M(Context context, f6c f6cVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = charSequence;
        alertDialog$Builder.j(str2, new pe(runnable, (byte) 4));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view != null) {
            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            o8Var.setClippingEnabled(true);
            o8Var.setAnimationStyle(2131755192);
            o8Var.setFocusable(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE));
            o8Var.setInputMethodMode(2);
            o8Var.getContentView().setFocusableInTouchMode(true);
            float f3 = 0.0f;
            View view2 = view;
            float f4 = 0.0f;
            while (view2 != view.getRootView()) {
                f3 += view2.getX();
                f4 += view2.getY();
                view2 = (View) view2.getParent();
                if (view2 == null) {
                    break;
                }
            }
            o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
            o8Var.b();
            return o8Var;
        }
        return null;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, f6c f6cVar, qr7 qr7Var) {
        View view;
        f6c a1 = j6c.a1(f6cVar);
        Activity X = cm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        ee[] eeVarArr = new ee[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1, context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = j6c.d5;
        m7c.X(editTextBoldCursor, i2, a1);
        m7c.D(editTextBoldCursor, j6c.Gi, a1);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(cm.M(16.0f), cm.M(11.0f), cm.M(16.0f), cm.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(j6c.k6, a1);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new wf(editTextBoldCursor, i, qr7Var, eeVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new bj(i, editTextBoldCursor));
        ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i2, a1)));
        i7c K = m7c.K(0.06f, i2);
        editTextBoldCursor.setBackground(Y);
        m7c.j(editTextBoldCursor, Y, K, null, a1);
        LinearLayout k = le9.k(context, 1);
        k.addView((View) editTextBoldCursor, zdf.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(k);
        eeVar.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new xf((Object) editTextBoldCursor, i, qr7Var, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131752564, null), new pd3((byte) 20));
        eeVarArr[0] = eeVar;
        if (eVar != null) {
            cm.X2(X, eVar.getClassGuid());
        }
        ee eeVar2 = eeVarArr[0];
        eeVar2.n0 = false;
        eeVar2.setOnDismissListener(new yf(editTextBoldCursor, eVar, X, (byte) 0));
        eeVarArr[0].setOnShowListener(new zf(editTextBoldCursor, (byte) 0));
        eeVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, f6c f6cVar, qr7 qr7Var) {
        O(context, eVar, on6.M0(2131744323, null), on6.M0(2131744330, null), on6.M0(2131744304, null), null, 12, on6.M0(2131751712, null), f6cVar, qr7Var);
    }

    public static sud Q(Context context, long j, final ck ckVar, f6c f6cVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int v0 = j6c.v0(null, j6c.d5, false);
        int v02 = j6c.v0(null, j6c.b5, false);
        j6c.v0(null, j6c.sj, false);
        j6c.v0(null, j6c.wj, false);
        j6c.v0(null, j6c.y8, false);
        j6c.v0(null, j6c.A8, false);
        int i7 = j6c.c6;
        j6c.v0(null, i7, false);
        int v03 = j6c.v0(null, j6c.Bi, false);
        int v04 = j6c.v0(null, j6c.xi, false);
        j6c.v0(null, j6c.zi, false);
        if (context == null) {
            return null;
        }
        final sud sudVar = new sud(context, f6cVar);
        Object obj = sudVar.b;
        ((jz0) obj).x0 = false;
        final s48 s48Var = new s48(context, f6cVar);
        s48Var.setTextColor(v0);
        s48Var.setTextOffset(cm.M(10.0f));
        s48Var.setItemCount(5);
        final ?? s48Var2 = new s48(context, f6cVar);
        s48Var2.setWrapSelectorWheel(true);
        s48Var2.setAllItemsCount(24);
        s48Var2.setItemCount(5);
        s48Var2.setTextColor(v0);
        s48Var2.setTextOffset(-cm.M(10.0f));
        final ?? s48Var3 = new s48(context, f6cVar);
        s48Var3.setWrapSelectorWheel(true);
        s48Var3.setAllItemsCount(60);
        s48Var3.setItemCount(5);
        s48Var3.setTextColor(v0);
        s48Var3.setTextOffset(-cm.M(34.0f));
        vi viVar = new vi(context, s48Var, s48Var2, s48Var3, (byte) 7);
        viVar.setOrientation(1);
        LinearLayout k = le9.k(context, 1);
        viVar.addView(k, zdf.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743894;
        } else {
            i2 = 2131746701;
        }
        textView.setText(on6.M0(i2, null));
        textView.setTextColor(v0);
        xv2.t(textView, 1, 20.0f);
        k.addView(textView, zdf.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        m7c.X(textView2, j6c.t6, f6cVar);
        xv2.q(14.0f, 1, 2131746700, textView2, null);
        k.addView(textView2, zdf.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        kw2 kw2Var = ep7.s1(ztc.w0).q4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = kw2Var.g(timeUnit) << 1;
        final long g2 = ep7.s1(ztc.w0).q4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(s48Var, zdf.l(0.5f, 0, 270));
        s48Var.setMinValue(0);
        s48Var.setMaxValue(365);
        s48Var.setWrapSelectorWheel(false);
        s48Var.setFormatter(new ue(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        q48 q48Var = new q48() {
            @Override
            public final void h(s48 s48Var4, int i9) {
                ek.g(ac.this, null, g, g2, i3, s48Var, s48Var2, s48Var3);
            }
        };
        s48Var.setOnValueChangedListener(q48Var);
        s48Var2.setMinValue(0);
        s48Var2.setMaxValue(23);
        linearLayout.addView((View) s48Var2, zdf.l(0.2f, 0, 270));
        s48Var2.setFormatter(new pd3((byte) 24));
        s48Var2.setOnValueChangedListener(q48Var);
        s48Var3.setMinValue(0);
        s48Var3.setMaxValue(59);
        s48Var3.setValue(0);
        s48Var3.setFormatter(new pd3((byte) 25));
        linearLayout.addView((View) s48Var3, zdf.l(0.3f, 0, 270));
        s48Var3.setOnValueChangedListener(q48Var);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            i4 = v02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                s48Var3.setValue(calendar.get(12));
                s48Var2.setValue(calendar.get(11));
                s48Var.setValue(timeInMillis);
            }
        } else {
            i4 = v02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i3, s48Var, s48Var2, s48Var3);
        acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cm.o());
        acVar.setBackground(b6c.e(v04, 8.0f));
        viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i9;
                s48 s48Var4 = s48Var;
                wj wjVar = s48Var2;
                xj xjVar = s48Var3;
                boolean g3 = ek.g(null, null, j3, j4, b, s48Var4, wjVar, xjVar);
                long epochMilli = LocalDate.now().plusDays(s48Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, wjVar.getValue());
                calendar2.set(12, xjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                ckVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((jz0) sudVar.b).z0.run();
            }
        });
        nkf.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        acVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748146;
        } else {
            i6 = 2131746698;
        }
        acVar2.setText(on6.M0(i6, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = cm.M(8.0f);
        int i10 = j6c.X5;
        int v05 = j6c.v0(null, i10, false);
        int v06 = j6c.v0(null, i5, false);
        w2a g0 = j6c.g0(M, M, M, M, v05, v06, v06);
        i7c M2 = m7c.M(i10);
        i7c M3 = m7c.M(i5);
        acVar2.setBackground(g0);
        m7c.j(acVar2, g0, M2, M3, null);
        viVar.addView(acVar2, zdf.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, ckVar, sudVar, (byte) 3));
        nkf.b(acVar2, 0.02f, 1.2f);
        jz0 jz0Var = (jz0) obj;
        jz0Var.Q = viVar;
        jz0Var.show();
        jz0Var.setOnDismissListener(new h5(zArr));
        jz0Var.n0(i4);
        jz0Var.E(i4);
        return sudVar;
    }

    public static ee R(e eVar, f6c f6cVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        mi6 mi6Var = new mi6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(on6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new qj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        mi6Var.setText(spannableString);
        mi6Var.setTextSize(1, 16.0f);
        m7c.G(mi6Var, j6c.e5, f6cVar);
        m7c.C(mi6Var, j6c.f5, f6cVar);
        mi6Var.setPadding(cm.M(23.0f), 0, cm.M(23.0f), 0);
        mi6Var.setMovementMethod(new yl((byte) 0));
        m7c.X(mi6Var, j6c.d5, f6cVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, eVar.getParentActivity());
        alertDialog$Builder.n(mi6Var);
        String M0 = on6.M0(2131753971, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.j(on6.M0(2131753969, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, f6c f6cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        alertDialog$Builder.a.V = on6.M0(2131748269, null);
        s48 s48Var = new s48(context, null);
        s48Var.setMinValue(0);
        s48Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            s48Var.setValue(i);
        } else if (i == 30) {
            s48Var.setValue(16);
        } else if (i == 60) {
            s48Var.setValue(17);
        } else if (i == 3600) {
            s48Var.setValue(18);
        } else if (i == 86400) {
            s48Var.setValue(19);
        } else if (i == 604800) {
            s48Var.setValue(20);
        } else if (i == 0) {
            s48Var.setValue(0);
        }
        s48Var.setFormatter(new wg((byte) 9));
        alertDialog$Builder.n(s48Var);
        alertDialog$Builder.g(on6.M0(2131751313, null), new n(encryptedChat, s48Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, i6c i6cVar, h6c h6cVar) {
        h6c h6cVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        m7c.F(editTextBoldCursor, j6c.o5, j6c.p5, j6c.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = on6.M0(2131747933, null);
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        char c = '\b';
        alertDialog$Builder.j(on6.M0(2131751712, null), new ffa((byte) 8));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(cm.V2(on6.M0(2131751073, null)));
        } else {
            textView.setText(on6.M0(2131751074, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(cm.M(23.0f), cm.M(12.0f), cm.M(23.0f), cm.M(6.0f));
        int i3 = j6c.d5;
        m7c.X(textView, i3, null);
        linearLayout.addView(textView, zdf.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        m7c.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(j6c.A6, null);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cm.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, zdf.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new hi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        y40.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        y40.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        y40.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        y40.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        y40.s(16711680, hashMap, "Red", 16711807, "Rose");
        y40.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        y40.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        y40.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        y40.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        y40.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        y40.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        y40.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        y40.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        y40.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        y40.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        y40.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        y40.s(65280, hashMap, "Green", 43115, "Jade");
        y40.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        y40.s(776785, hashMap, "Malachite", 10026904, "Mint");
        y40.s(11394989, hashMap, "Moss", 3234721, "Azure");
        y40.s(255, hashMap, "Blue", 18347, "Cobalt");
        y40.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        y40.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        y40.s(128, hashMap, "Navy", 3101086, "Sapphire");
        y40.s(7788522, hashMap, "Sky", 32896, "Teal");
        y40.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        y40.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        y40.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        y40.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        y40.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        y40.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        y40.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        y40.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        y40.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        y40.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        y40.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        y40.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        y40.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        y40.s(15653316, hashMap, "Almond", 16776656, "Cream");
        y40.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        y40.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        y40.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        y40.s(16777215, hashMap, "White", 8421504, "Gray");
        y40.s(0, hashMap, "Black", 15266260, "Chrome");
        y40.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        y40.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        y40.s(2499381, hashMap, "Steel", 5220413, "Apple");
        y40.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        y40.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (h6cVar == null) {
            h6cVar2 = j6c.A0().i(false);
        } else {
            h6cVar2 = h6cVar;
        }
        if (h6cVar2 == null || (i2 = h6cVar2.c) == 0) {
            i2 = cm.q(j6c.p0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        int i4 = Integer.MAX_VALUE;
        for (Map.Entry entry : hashMap.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i5 = (red + red2) / 2;
            int i6 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            char c2 = c;
            int i7 = ((green2 << 2) * green2) + ((((i5 + 512) * i6) * i6) >> 8) + ((((767 - i5) * blue2) * blue2) >> 8);
            if (i7 < i4) {
                str2 = (String) entry.getValue();
                i4 = i7;
            }
            c = c2;
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = ny6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        zf zfVar = new zf(editTextBoldCursor, (byte) 2);
        ee eeVar = alertDialog$Builder.a;
        eeVar.setOnShowListener(zfVar);
        eVar.showDialog(eeVar);
        editTextBoldCursor.requestFocus();
        eeVar.d(-1).setOnClickListener(new ii(eVar, editTextBoldCursor, h6cVar, i6cVar, eeVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, yvc yvcVar) {
        if (activity == null) {
            return;
        }
        int v0 = j6c.v0(null, j6c.d5, false);
        int v02 = j6c.v0(null, j6c.b5, false);
        j6c.v0(null, j6c.sj, false);
        j6c.v0(null, j6c.wj, false);
        j6c.v0(null, j6c.y8, false);
        j6c.v0(null, j6c.A8, false);
        j6c.v0(null, j6c.c6, false);
        j6c.v0(null, j6c.Bi, false);
        j6c.v0(null, j6c.xi, false);
        j6c.v0(null, j6c.zi, false);
        jz0 i4 = wz8.i(activity, false, 1, null);
        i4.x0 = false;
        ?? s48Var = new s48(activity, null);
        vi viVar = new vi(activity, s48Var);
        viVar.setOrientation(0);
        viVar.setWeightSum(1.0f);
        s48Var.setAllItemsCount(24);
        s48Var.setItemCount(5);
        s48Var.setTextColor(v0);
        s48Var.setGravity(5);
        s48Var.setTextOffset(-cm.M(12.0f));
        ?? s48Var2 = new s48(activity, null);
        s48Var2.setWrapSelectorWheel(true);
        s48Var2.setAllItemsCount(60);
        s48Var2.setItemCount(5);
        s48Var2.setTextColor(v0);
        s48Var2.setGravity(3);
        s48Var2.setTextOffset(cm.M(12.0f));
        final eh ehVar = new eh(i2, i3, (ui) s48Var, (wi) s48Var2, i, viVar);
        viVar.addView((View) s48Var, zdf.l(0.5f, 0, 270));
        s48Var.setFormatter(new wg((byte) 10));
        s48Var.setOnValueChangedListener(new q48() {
            @Override
            public final void h(s48 s48Var3, int i5) {
                byte b = r2;
                eh ehVar2 = ehVar;
                switch (b) {
                    case 0:
                        ehVar2.a(Boolean.TRUE);
                        return;
                    default:
                        ehVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        viVar.addView((View) s48Var2, zdf.l(0.5f, 0, 270));
        s48Var2.setFormatter(new wg((byte) 11));
        s48Var2.setOnValueChangedListener(new q48() {
            @Override
            public final void h(s48 s48Var3, int i5) {
                byte b = r2;
                eh ehVar2 = ehVar;
                switch (b) {
                    case 0:
                        ehVar2.a(Boolean.TRUE);
                        return;
                    default:
                        ehVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        ehVar.a(Boolean.FALSE);
        xi xiVar = new xi(activity, s48Var, s48Var2);
        xiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        xiVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        xiVar.addView(viVar, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        f71 f71Var = new f71(null, activity, true);
        f71Var.setRoundRadius(24);
        f71Var.i(on6.M0(2131745270, null), false, true);
        f71Var.setOnClickListener(new g5(r1, (byte) 1));
        xiVar.addView(f71Var, zdf.t(-1, 48, 0, 16, 12, 16, 12));
        i4.Q = xiVar;
        i4.show();
        i4.setOnDismissListener(new yf(yvcVar, s48Var, s48Var2, (byte) 1));
        i4.n0(v02);
        i4.E(v02);
        jz0[] jz0VarArr = {i4};
    }

    public static ee V(Activity activity, final long j, final long j2, String str, final Runnable runnable, f6c f6cVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = ep7.s1(ztc.w0).c4;
        boolean z2 = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{on6.M0(2131743135, null), on6.M0(2131744964, null), on6.M0(2131748405, null), on6.M0(2131743134, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{on6.M0(2131743134, null), on6.M0(2131743135, null), on6.M0(2131744964, null), on6.M0(2131748405, null), on6.M0(2131747427, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = nk4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            ji9 ji9Var = new ji9(activity, f6cVar);
            ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            ji9Var.setTag(Integer.valueOf(i3));
            a(ji9Var, j6c.a7, j6c.y5, f6cVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            ji9Var.b(str3, z);
            m.addView(ji9Var);
            ji9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
                    long j3 = j;
                    int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    String str4 = str2;
                    if (i4 != 0) {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str4, 0);
                        } else if (i5 == 1) {
                            edit.putInt(str4, 1);
                        } else if (i5 == 2) {
                            edit.putInt(str4, 3);
                        } else if (i5 == 3) {
                            edit.putInt(str4, 2);
                        }
                        t38.n(ztc.w0).f(j3, j2);
                    } else {
                        int i6 = iArr2[0];
                        if (i6 == 0) {
                            edit.putInt(str4, 2);
                        } else if (i6 == 1) {
                            edit.putInt(str4, 0);
                        } else if (i6 == 2) {
                            edit.putInt(str4, 1);
                        } else if (i6 == 3) {
                            edit.putInt(str4, 3);
                        } else if (i6 == 4) {
                            edit.putInt(str4, 4);
                        }
                        if (str4.equals("vibrate_channel")) {
                            t38.n(ztc.w0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            t38.n(ztc.w0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = ztc.w0;
                            if (equals) {
                                t38.n(i7).g(4);
                            } else {
                                t38.n(i7).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z2 = true;
        }
        String M0 = on6.M0(2131743136, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(on6.M0(2131752564, null), null);
        return eeVar;
    }

    public static ee W(Context context, f6c f6cVar, String[] strArr, int i, String str, String str2, lx2 lx2Var) {
        f6c f6cVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    f6cVar2 = f6cVar;
                    z = true;
                    break;
                }
            }
        }
        f6cVar2 = f6cVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, context);
        int i3 = j6c.F5;
        alertDialog$Builder.l(i, 72, j6c.v0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder V2 = cm.V2(str);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = V2;
        if (z) {
            i2 = 2131746906;
        } else {
            i2 = 2131752884;
        }
        alertDialog$Builder.j(on6.M0(i2, null), new vg(z, context, atomicBoolean, lx2Var, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131752879, null), new n(atomicBoolean, lx2Var, (byte) 6));
        eeVar.setOnDismissListener(new cg(atomicBoolean, lx2Var, (byte) 1));
        return eeVar;
    }

    public static void X(int i, long j, int i2, yvc yvcVar) {
        Y(i, j, i2, yvcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.yvc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek.Y(int, long, int, yvc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, yvc yvcVar) {
        f6c y93Var;
        f6c f6cVar;
        if (arrayList.isEmpty()) {
            yvcVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long M1 = ep7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = gl3.j(ep7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            afb.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && ep7.s1(i).d4.getLong(wz8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = cm.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.q0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        y93Var = S.getResourceProvider();
                        f6cVar = y93Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', on6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, on6.M0(2131748236, null), spannableStringBuilder, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gf(i, max, f6cVar, yvcVar, v0, arrayList, hashMap), f6cVar, true);
                        return true;
                    }
                } else {
                    f6cVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', on6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, on6.M0(2131748236, null), spannableStringBuilder2, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gf(i, max, f6cVar, yvcVar, v0, arrayList, hashMap), f6cVar, true);
                    return true;
                }
            }
            y93Var = new y93();
            f6cVar = y93Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) cm.V2(on6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) cm.V2(on6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', on6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, on6.M0(2131748236, null), spannableStringBuilder22, on6.M0(2131748249, null), on6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new gf(i, max, f6cVar, yvcVar, v0, arrayList, hashMap), f6cVar, true);
            return true;
        }
        yvcVar.a(hashMap);
        return false;
    }

    public static void a(ji9 ji9Var, int i, int i2, f6c f6cVar) {
        for (int i3 = 0; i3 < ji9Var.getChildCount(); i3++) {
            View childAt = ji9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                m7c.O((RadioButton) childAt, i, i2, f6cVar);
                return;
            }
        }
        ji9Var.a(j6c.u0(i, f6cVar), j6c.u0(i2, f6cVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = ep7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = gl3.j(ep7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > ep7.s1(i).d4.getLong(wz8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(s48 s48Var, s48 s48Var2, s48 s48Var3) {
        int i;
        int i2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i3 = 1;
        int i4 = calendar.get(1);
        int i5 = calendar.get(2);
        int i6 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        int i8 = calendar.get(2);
        int i9 = calendar.get(5);
        s48Var3.setMaxValue(i7);
        s48Var3.setMinValue(i4);
        int value = s48Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        s48Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        s48Var2.setMinValue(i2);
        int value2 = s48Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        s48Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        s48Var.setMinValue(i3);
    }

    public static void b0(dk dkVar, ee eeVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            cm.w1(dkVar);
            String obj = dkVar.getText().toString();
            int i = j6c.a;
            i6c i6cVar = new i6c();
            File h = a.h();
            i6cVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            i6cVar.a = obj;
            j6c.e0 = j6c.Z0(j6c.I.m0);
            i6cVar.I = ztc.w0;
            j6c.v1(i6cVar, true, true, false);
            v18.e().k(v18.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), i6cVar);
            eeVar.dismiss();
            SharedPreferences e1 = ep7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), on6.M0(2131751669, null), 1).show();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public static long c(f71 f71Var, s48 s48Var, s48 s48Var2, s48 s48Var3, s48 s48Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((s48Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (s48Var2.getValue() - 120) % 12);
        s48Var.setMinValue(1);
        s48Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = s48Var.getValue();
        int value3 = s48Var3.getValue();
        int value4 = s48Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (f71Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            f71Var.setText(on6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.ee c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):ee");
    }

    public static void d(s48 s48Var, s48 s48Var2, s48 s48Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        s48Var3.setMinValue(i3);
        int value = s48Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        s48Var2.setMinValue(i);
        int value2 = s48Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        s48Var.setMinValue(i2);
    }

    public static void d0(Context context, f6c f6cVar, String str, TLRPC.WebPage webPage, final yvc yvcVar, b92 b92Var) {
        final View view;
        Activity X = cm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final ee[] eeVarArr = new ee[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(2131746759, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131746760, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = j6c.d5;
        m7c.X(editTextBoldCursor, i, f6cVar);
        m7c.D(editTextBoldCursor, j6c.Gi, f6cVar);
        editTextBoldCursor.setHint(on6.M0(2131746758, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(cm.M(16.0f), cm.M(13.0f), cm.M(16.0f), cm.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(j6c.k6, f6cVar);
        if (str != null) {
            editTextBoldCursor.setText(str);
            editTextBoldCursor.setSelection(str.length());
        }
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                boolean matches;
                if (i2 != 6) {
                    return false;
                }
                ij ijVar = ij.this;
                String trim = ijVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = ek.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    cm.C3(ijVar);
                    return true;
                }
                yvcVar.a(trim);
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    eeVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i, f6cVar)));
        i7c K = m7c.K(0.06f, i);
        editTextBoldCursor.setBackground(Y);
        m7c.j(editTextBoldCursor, Y, K, null, f6cVar);
        LinearLayout k = le9.k(context, 1);
        k.addView((View) editTextBoldCursor, zdf.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = mjd.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            mjd mjdVar = new mjd(context, f6cVar);
            mjdVar.setWebPage(webPage);
            k.addView(mjdVar, zdf.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(k);
        eeVar.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
        alertDialog$Builder.j(on6.M0(2131751313, null), new n(editTextBoldCursor, yvcVar, (byte) 8));
        alertDialog$Builder.g(on6.M0(2131752564, null), new wg((byte) 8));
        if (b92Var != null) {
            alertDialog$Builder.h(on6.M0(2131751557, null), new l0(b92Var, (byte) 14));
        }
        eeVarArr[0] = eeVar;
        eeVar.n0 = false;
        eeVar.setOnDismissListener(new n1(editTextBoldCursor, (byte) 2));
        eeVarArr[0].setOnShowListener(new dh(editTextBoldCursor, (byte) 0));
        eeVarArr[0].show();
        TextView textView = (TextView) eeVarArr[0].d(-3);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
    }

    public static void e(TextView textView, s48 s48Var, gj gjVar, hj hjVar) {
        String str;
        String str2;
        int value = s48Var.getValue();
        int value2 = gjVar.getValue();
        int value3 = hjVar.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
        int i = timeInMillis / 86400;
        int i2 = (timeInMillis % 86400) / 3600;
        int i3 = (timeInMillis % 3600) / 60;
        String str3 = "";
        if (i <= 0) {
            str = "";
        } else {
            str = on6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = on6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = on6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(on6.a0(null, null, 2131746780, on6.a0(null, null, 2131746779, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = on6.M0(2131689472, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            String str = tL_error.text;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -2120721660:
                    if (str.equals("CHANNELS_ADMIN_LOCATED_TOO_MUCH")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2012133105:
                    if (str.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1763467626:
                    if (str.equals("USERS_TOO_FEW")) {
                        c = 2;
                        break;
                    }
                    break;
                case -538116776:
                    if (str.equals("USER_BLOCKED")) {
                        c = 3;
                        break;
                    }
                    break;
                case -512775857:
                    if (str.equals("USER_RESTRICTED")) {
                        c = 4;
                        break;
                    }
                    break;
                case -454039871:
                    if (str.equals("PEER_FLOOD")) {
                        c = 5;
                        break;
                    }
                    break;
                case -420079733:
                    if (str.equals("BOTS_TOO_MUCH")) {
                        c = 6;
                        break;
                    }
                    break;
                case 98635865:
                    if (str.equals("USER_KICKED")) {
                        c = 7;
                        break;
                    }
                    break;
                case 517420851:
                    if (str.equals("USER_BOT")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 845559454:
                    if (str.equals("YOU_BLOCKED_USER")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 916342611:
                    if (str.equals("USER_ADMIN_INVALID")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1047173446:
                    if (str.equals("CHAT_ADMIN_BAN_REQUIRED")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1167301807:
                    if (str.equals("USERS_TOO_MUCH")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 1227003815:
                    if (str.equals("USER_ID_INVALID")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 1253103379:
                    if (str.equals("ADMINS_TOO_MUCH")) {
                        c = 14;
                        break;
                    }
                    break;
                case 1355367367:
                    if (str.equals("CHANNELS_TOO_MUCH")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1377621075:
                    if (str.equals("USER_CHANNELS_TOO_MUCH")) {
                        c = 16;
                        break;
                    }
                    break;
                case 1623167701:
                    if (str.equals("USER_NOT_MUTUAL_CONTACT")) {
                        c = 17;
                        break;
                    }
                    break;
                case 1754587486:
                    if (str.equals("CHAT_ADMIN_INVITE_REQUIRED")) {
                        c = 18;
                        break;
                    }
                    break;
                case 1916725894:
                    if (str.equals("USER_PRIVACY_RESTRICTED")) {
                        c = 19;
                        break;
                    }
                    break;
                case 1965565720:
                    if (str.equals("USER_ALREADY_PARTICIPANT")) {
                        c = 20;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    eeVar.X = on6.M0(2131748440, null);
                    break;
                case 1:
                    eeVar.X = on6.M0(2131746198, null);
                    break;
                case 2:
                    eeVar.X = on6.M0(2131751707, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        eeVar.X = on6.M0(2131752230, null);
                        break;
                    } else {
                        eeVar.X = on6.M0(2131749074, null);
                        break;
                    }
                case 4:
                    eeVar.X = on6.M0(2131743250, null);
                    break;
                case 5:
                    eeVar.X = on6.M0(2131747736, null);
                    alertDialog$Builder.g(on6.M0(2131748006, null), new i6(eVar, (byte) 1));
                    break;
                case 6:
                    if (z) {
                        eeVar.X = on6.M0(2131752228, null);
                        break;
                    } else {
                        eeVar.X = on6.M0(2131749072, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        eeVar.X = on6.M0(2131754357, null);
                        break;
                    } else {
                        eeVar.X = on6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    eeVar.X = on6.M0(2131742261, null);
                    break;
                case '\n':
                    eeVar.X = on6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        eeVar.X = on6.M0(2131752231, null);
                        break;
                    } else {
                        eeVar.X = on6.M0(2131749075, null);
                        break;
                    }
                case 14:
                    if (z) {
                        eeVar.X = on6.M0(2131752229, null);
                        break;
                    } else {
                        eeVar.X = on6.M0(2131749073, null);
                        break;
                    }
                case 15:
                    eeVar.V = on6.M0(2131752242, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        eeVar.X = on6.M0(2131752244, null);
                        break;
                    } else {
                        eeVar.X = on6.M0(2131752243, null);
                        break;
                    }
                case 16:
                    eeVar.V = on6.M0(2131752242, null);
                    eeVar.X = on6.M0(2131743279, null);
                    break;
                case 17:
                    if (z) {
                        eeVar.X = on6.M0(2131752227, null);
                        break;
                    } else {
                        eeVar.X = on6.M0(2131749071, null);
                        break;
                    }
                case 18:
                    eeVar.X = on6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        eeVar.X = on6.M0(2131748796, null);
                        break;
                    } else if (z) {
                        eeVar.X = on6.M0(2131748797, null);
                        break;
                    } else {
                        eeVar.X = on6.M0(2131748794, null);
                        break;
                    }
                case 20:
                    eeVar.V = on6.M0(2131742824, null);
                    eeVar.X = on6.M0(2131742894, null);
                    break;
                default:
                    eeVar.X = on6.M0(2131751064, null) + "\n" + tL_error.text;
                    break;
            }
            y40.v(null, 2131747437, alertDialog$Builder, null);
        }
    }

    public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
        TLRPC.User user;
        if (tL_messages_invitedUsers != null && !tL_messages_invitedUsers.missing_invitees.isEmpty() && chat != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                i2++;
                TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                if (tL_messages_invitedUsers.updates != null) {
                    for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                        user = tL_messages_invitedUsers.updates.users.get(i3);
                        if (user.id == tL_missingInvitee2.user_id) {
                            break;
                        }
                    }
                }
                user = null;
                if (user == null) {
                    user = ep7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
                }
                if (user != null) {
                    arrayList.add(user);
                    if (tL_missingInvitee2.premium_required_for_pm) {
                        arrayList2.add(Long.valueOf(user.id));
                    }
                    if (tL_missingInvitee2.premium_would_allow_invite) {
                        arrayList3.add(Long.valueOf(user.id));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                cm.g3(new tj7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static ee f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, yvc yvcVar, f6c f6cVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            yvcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        gk2[] gk2VarArr = new gk2[1];
        boolean[] zArr = {false};
        ac acVar = new ac(activity, (byte) 10);
        v18.i(acVar);
        m7c.X(acVar, j6c.d5, f6cVar);
        acVar.setTextSize(1, 16.0f);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        acVar.setGravity(i | 48);
        acVar.setText(charSequence);
        ni niVar = new ni(activity, gk2VarArr, (byte) 1);
        ee eeVar = alertDialog$Builder.a;
        eeVar.K = (byte) 6;
        alertDialog$Builder.n(niVar);
        TextView textView = new TextView(activity);
        nk4.w(textView, j6c.y8, f6cVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        niVar.addView(textView, zdf.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        niVar.addView(acVar, zdf.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            gk2 gk2Var = new gk2(1, f6cVar, activity);
            gk2VarArr[0] = gk2Var;
            int i7 = j6c.c6;
            w2a c0 = j6c.c0(j6c.u0(i7, f6cVar), 7, cm.M(12.0f));
            i7c M2 = m7c.M(i7);
            gk2Var.setBackground(c0);
            m7c.j(gk2Var, c0, null, M2, f6cVar);
            gk2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (on6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            gk2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            gk2VarArr[0].e(charSequence2, "", false, false, false);
            gk2 gk2Var2 = gk2VarArr[0];
            if (on6.a0) {
                i6 = cm.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = cm.M(12.0f);
            if (on6.a0) {
                M = 0;
            } else {
                M = cm.M(4.0f);
            }
            gk2Var2.setPadding(i6, M3, M, cm.M(12.0f));
            niVar.addView(gk2VarArr[0], zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            gk2VarArr[0].setOnClickListener(new ye(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new ze((byte) 0, yvcVar, zArr));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        if (z) {
            eeVar.Y0 = true;
        }
        eeVar.show();
        return eeVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, s48 s48Var, s48 s48Var2, s48 s48Var3) {
        long j3;
        int i2;
        long j4;
        int i3;
        int i4;
        int i5;
        long j5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        String G;
        int i8;
        int i9;
        int i10;
        int value = s48Var.getValue();
        int value2 = s48Var2.getValue();
        int value3 = s48Var3.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        int i11 = calendar.get(1);
        calendar.get(6);
        if (j2 > 0) {
            i2 = i11;
            calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            calendar.set(14, 0);
            j3 = currentTimeMillis;
            i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
            j4 = calendar.getTimeInMillis();
            i4 = 23;
            i5 = 59;
        } else {
            j3 = currentTimeMillis;
            i2 = i11;
            j4 = j2;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i12 = i5;
        if (j > 0) {
            j5 = TimeUnit.SECONDS.toMillis(j);
        } else {
            j5 = 60000;
        }
        long j6 = j5;
        long j7 = j3 + j6;
        calendar.setTimeInMillis(j7);
        int i13 = calendar.get(11);
        int i14 = calendar.get(12);
        long j8 = j4;
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        s48Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            s48Var.setMaxValue(i3);
        }
        int value4 = s48Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        s48Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            s48Var2.setMaxValue(i10);
        }
        int value5 = s48Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        s48Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            s48Var3.setMaxValue(i9);
        }
        int value6 = s48Var3.getValue();
        if (timeInMillis <= j7) {
            calendar.setTimeInMillis(j7);
        } else if (i15 > 0 && timeInMillis > j8) {
            calendar.setTimeInMillis(j8);
        }
        int i16 = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value4);
        calendar.set(11, value5);
        calendar.set(12, value6);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        if (textView != null) {
            if (value4 == 0) {
                i8 = 0;
            } else if (i2 == i16) {
                i8 = 1;
            } else {
                i8 = 2;
            }
            textView.setText(on6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = on6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = on6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = on6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = on6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(on6.a0("VoipChannelScheduleInfo", null, 2131742981, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(on6.a0("VoipGroupScheduleInfo", null, 2131742860, objArr2));
            }
        } else {
            z = true;
            z2 = false;
        }
        if (timeInMillis - j3 > j6) {
            return z;
        }
        return z2;
    }

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.lr7 r37, defpackage.f6c r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, lr7, f6c):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (gl3.y(j) && (M0 = ep7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !dg2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = ep7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = sr7.a0(i).H0(M0.id, dg2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, on6.M0(2131744900, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(zw1 zw1Var, ug7 ug7Var, long j, f6c f6cVar, ko1 ko1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (zw1Var.getParentActivity() != null && ug7Var != null) {
            k5 accountInstance = zw1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = ep7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = ep7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, zw1Var.getParentActivity());
                ee eeVar = alertDialog$Builder.a;
                eeVar.Q0 = false;
                eeVar.R = new n1(ko1Var, (byte) 3);
                eeVar.V = on6.M0(2131753678, null);
                if (user != null) {
                    eeVar.X = cm.V2(on6.a0("BlockUserReplyAlert", null, 2131753672, muc.k(user, true)));
                } else {
                    eeVar.X = cm.V2(on6.a0("BlockUserReplyAlert", null, 2131753672, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(zw1Var.getParentActivity());
                linearLayout.setOrientation(1);
                gk2[] gk2VarArr = {new gk2(1, f6cVar, zw1Var.getParentActivity())};
                gk2VarArr[0].setBackgroundDrawable(j6c.K0(false));
                gk2VarArr[0].setTag(0);
                gk2VarArr[0].e(on6.M0(2131751461, null), "", true, false, false);
                gk2 gk2Var = gk2VarArr[0];
                if (on6.a0) {
                    M = cm.M(16.0f);
                } else {
                    M = cm.M(8.0f);
                }
                if (on6.a0) {
                    M2 = cm.M(8.0f);
                } else {
                    M2 = cm.M(16.0f);
                }
                gk2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(gk2VarArr[0], zdf.o(-1, -2));
                gk2VarArr[0].setOnClickListener(new ef(gk2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(on6.M0(2131753681, null), new fi(user, accountInstance, zw1Var, chat, ug7Var, gk2VarArr, f6cVar));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                zw1Var.showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                }
            }
        }
    }

    public static ee i(Activity activity, ak akVar) {
        if (ztc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        ee eeVar = alertDialog$Builder.a;
        fd fdVar = eeVar.M0;
        ee[] eeVarArr = new ee[1];
        LinearLayout m = nk4.m(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (ztc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = ztc.h(i).f();
                ld0 ld0Var = l5Var.e;
                ld0Var.q(f);
                l5Var.a.l(gz2.m(0, f.first_name, f.last_name), false);
                xf0 xf0Var = l5Var.c;
                xf0Var.getImageReceiver().d = i;
                xf0Var.g(f, ld0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
                l5Var.setBackgroundDrawable(j6c.K0(false));
                m.addView(l5Var, zdf.o(-1, 50));
                l5Var.setOnClickListener(new b0(eeVarArr, fdVar, akVar, (byte) 4));
            }
        }
        eeVar.V = on6.M0(2131745269, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(on6.M0(2131752564, null), null);
        eeVarArr[0] = eeVar;
        return eeVar;
    }

    public static void i0(Context context, int i, long j) {
        jz0 i2 = le9.i(1, null, context, false);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        k.addView(frameLayout, zdf.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232804);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, zdf.e(-1, -1, 17));
        int M = cm.M(80.0f);
        int i3 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.v0(null, i3, false));
        i7c M2 = m7c.M(i3);
        frameLayout2.setBackground(H);
        m7c.j(frameLayout2, H, M2, null, null);
        frameLayout.addView(frameLayout2, zdf.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i4 = j6c.A6;
        nk4.w(textView, i4, null, 1, 20.0f);
        textView.setText(on6.M0(2131752599, null));
        textView.setGravity(17);
        TextView m = wz8.m(k, textView, zdf.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        m7c.X(m, i4, null);
        m.setTextSize(1, 14.0f);
        le9.r(null, null, 2131752600, new Object[]{gl3.k(i, j)}, m);
        m.setGravity(17);
        k.addView(m, zdf.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        f71 f71Var = new f71(null, context, true);
        f71Var.i(on6.M0(2131752601, null), false, true);
        k.addView(f71Var, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        i2.Q = k;
        f71Var.setOnClickListener(new ei(i, f71Var, i2, j));
        i2.D();
        i2.show();
    }

    public static ee j(Context context, f6c f6cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(2131754228, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = M0;
        int i = j6c.F5;
        alertDialog$Builder.l(2131624135, 72, j6c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(on6.M0(2131746906, null), new lh(context, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131751731, null), null);
        return eeVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = on6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = on6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = on6.M0(2131689472, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.a0("FloodWaitTime", null, 2131750640, G);
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            eVar.showDialog(eeVar, true, null);
        }
    }

    public static void k(Context context, f6c f6cVar, ck ckVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = j6c.d5;
        if (f6cVar != null) {
            v0 = f6cVar.f(i);
            v02 = f6cVar.f(j6c.b5);
            f6cVar.f(j6c.sj);
            f6cVar.f(j6c.wj);
            f6cVar.f(j6c.y8);
            f6cVar.f(j6c.A8);
            f6cVar.f(j6c.c6);
            v03 = f6cVar.f(j6c.Bi);
            v04 = f6cVar.f(j6c.xi);
            v05 = f6cVar.f(j6c.zi);
        } else {
            v0 = j6c.v0(null, i, false);
            v02 = j6c.v0(null, j6c.b5, false);
            j6c.v0(null, j6c.sj, false);
            j6c.v0(null, j6c.wj, false);
            j6c.v0(null, j6c.y8, false);
            j6c.v0(null, j6c.A8, false);
            j6c.v0(null, j6c.c6, false);
            v03 = j6c.v0(null, j6c.Bi, false);
            v04 = j6c.v0(null, j6c.xi, false);
            v05 = j6c.v0(null, j6c.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        int i4 = v02;
        int i5 = v03;
        sud sudVar = new sud(context, f6cVar);
        Object obj = sudVar.b;
        ((jz0) obj).x0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        lj ljVar = new lj(context, f6cVar, iArr);
        ljVar.setMinValue(0);
        ljVar.setMaxValue(16);
        ljVar.setTextColor(v0);
        ljVar.setValue(0);
        ljVar.setFormatter(new kh(iArr, (byte) 0));
        mj mjVar = new mj(context, ljVar, (byte) 0);
        mjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        mjVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131753863, null));
        textView.setTextColor(v0);
        xv2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        mjVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        nj njVar = new nj(context, true, true, false, (byte) 0);
        linearLayout.addView(ljVar, zdf.l(1.0f, 0, 270));
        njVar.setPadding(0, 0, 0, 0);
        njVar.setGravity(17);
        njVar.setTextColor(i5);
        njVar.setTextSize(cm.M(14.0f));
        njVar.setTypeface(cm.o());
        int M = cm.M(8.0f);
        njVar.setBackgroundDrawable(j6c.g0(M, M, M, M, i2, i3, i3));
        mjVar.addView(njVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
        njVar.setText(on6.M0(2131751393, null));
        ljVar.setOnValueChangedListener(new l0(njVar, (byte) 15));
        njVar.setOnClickListener(new xg(iArr, ljVar, ckVar, sudVar, (byte) 1));
        jz0 jz0Var = (jz0) obj;
        jz0Var.Q = mjVar;
        jz0Var.show();
        jz0Var.n0(i4);
        jz0Var.E(i4);
    }

    public static void k0(Context context, f6c f6cVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = ep7.s1(i).b2(j);
        LinearLayout k = le9.k(context, 1);
        k.addView(new pbb(context, starGift, b2), zdf.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTextSize(1, 16.0f);
        le9.r(null, null, 2131749308, new Object[]{gl3.G(null, null, b2)}, textView);
        k.addView(textView, zdf.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(on6.M0(2131749309, null), new pe(runnable, (byte) 1));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    public static sud l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, yvc yvcVar, Runnable runnable, boolean z, boolean z2, f6c f6cVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        sud sudVar = new sud(context, f6cVar);
        Object obj = sudVar.b;
        ((jz0) obj).x0 = false;
        s48 s48Var = new s48(context, f6cVar);
        s48Var.setTextOffset(cm.M(10.0f));
        s48Var.setItemCount(5);
        s48 s48Var2 = new s48(context, f6cVar);
        s48Var2.setItemCount(5);
        s48Var2.setTextOffset(-cm.M(10.0f));
        s48 s48Var3 = new s48(context, f6cVar);
        s48Var3.setItemCount(5);
        s48Var3.setTextOffset(-cm.M(24.0f));
        dj djVar = new dj(context, s48Var, s48Var2, s48Var3);
        djVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        djVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        djVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        te teVar = new te(s48Var3, i7, s48Var, s48Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(s48Var, zdf.l(0.25f, 0, 270));
        s48Var.setMinValue(1);
        s48Var.setMaxValue(31);
        s48Var.setWrapSelectorWheel(false);
        s48Var.setFormatter(new pd3((byte) 17));
        l0 l0Var = new l0(teVar, (byte) 9);
        s48Var.setOnScrollListener(l0Var);
        s48Var2.setMinValue(0);
        s48Var2.setMaxValue(11);
        s48Var2.setWrapSelectorWheel(false);
        linearLayout.addView(s48Var2, zdf.l(0.5f, 0, 270));
        s48Var2.setFormatter(new pd3((byte) 18));
        s48Var2.setOnScrollListener(l0Var);
        s48Var3.setMinValue(i3);
        s48Var3.setMaxValue(i7);
        s48Var3.setWrapSelectorWheel(false);
        s48Var3.setFormatter(new ue(i7, (byte) 0));
        linearLayout.addView(s48Var3, zdf.l(0.25f, 0, 270));
        s48Var3.setOnScrollListener(l0Var);
        if (tL_birthday != null) {
            s48Var.setValue(tL_birthday.day);
            s48Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                s48Var3.setValue(tL_birthday.year);
            } else {
                s48Var3.setValue(i7);
            }
        } else {
            s48Var.setValue(calendar.get(5));
            s48Var2.setValue(calendar.get(2));
            s48Var3.setValue(i7);
        }
        teVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            mi6 mi6Var = new mi6(context, null);
            mi6Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
            mi6Var.setTextSize(1, 13.0f);
            m7c.X(mi6Var, j6c.k5, f6cVar);
            m7c.G(mi6Var, j6c.Rc, f6cVar);
            mi6Var.setGravity(17);
            frameLayout2.addView(mi6Var, zdf.e(-2, -2, 17));
            djVar.addView(frameLayout2, zdf.o(-1, -2));
            int i8 = ztc.w0;
            ce ceVar = new ce(i8, mi6Var, (byte) 1);
            ceVar.run();
            v18.f(i8).h(frameLayout2, v18.m0, new di2(ceVar, (byte) 2));
            gz2.r(i8).D(false);
        }
        if (z) {
            f71 f71Var = new f71(f6cVar, context, false);
            f71Var.i(on6.M0(2131751629, null), false, true);
            f71Var.setOnClickListener(new ve(s48Var3, i7, teVar, (byte) 0));
            djVar.addView(f71Var, zdf.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        textView2.setGravity(17);
        m7c.X(textView2, j6c.Bi, f6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setText(str2);
        int M = cm.M(24.0f);
        int i9 = j6c.xi;
        int u0 = j6c.u0(i9, f6cVar);
        int i10 = j6c.zi;
        int u02 = j6c.u0(i10, f6cVar);
        w2a g0 = j6c.g0(M, M, M, M, u0, u02, u02);
        i7c M2 = m7c.M(i9);
        i7c M3 = m7c.M(i10);
        textView2.setBackground(g0);
        m7c.j(textView2, g0, M2, M3, f6cVar);
        nkf.b(textView2, 0.02f, 1.2f);
        if (z) {
            i = 0;
        } else {
            i = 15;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = 16;
        }
        djVar.addView(textView2, zdf.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new we(s48Var, s48Var2, s48Var3, i7, sudVar, yvcVar));
        if (z2) {
            f71 f71Var2 = new f71(f6cVar, context, false);
            f71Var2.i(on6.M0(2131753701, null), false, true);
            f71Var2.f();
            f71Var2.setOnClickListener(new s(sudVar, yvcVar, (byte) 12));
            djVar.addView(f71Var2, zdf.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((jz0) obj).Q = djVar;
        return sudVar;
    }

    public static void l0(Context context, f6c f6cVar, String str, boolean z, final rvc rvcVar) {
        int i;
        if (!cm.F1(context)) {
            return;
        }
        final ee[] eeVarArr = new ee[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(2131747385, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = j6c.d5;
        m7c.X(textView, i2, f6cVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(cm.M(14.0f), cm.M(12.0f), cm.M(14.0f), cm.M(12.0f));
        ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i2, f6cVar)));
        i7c K = m7c.K(0.06f, i2);
        textView.setBackground(Y);
        m7c.j(textView, Y, K, null, f6cVar);
        final gk2 gk2Var = new gk2(1, f6cVar, context);
        gk2Var.setMultiline(true);
        gk2Var.getTextView().getLayoutParams().width = -1;
        gk2Var.getTextView().setSingleLine(false);
        gk2Var.getTextView().setMaxLines(3);
        gk2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752852;
        } else {
            i = 2131752851;
        }
        gk2Var.e(on6.M0(i, null), "", false, false, false);
        gk2Var.setOnClickListener(new me(gk2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, zdf.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(gk2Var, zdf.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        eeVar.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
        alertDialog$Builder.j(on6.M0(2131747423, null), new wd() {
            @Override
            public final void p(ee eeVar2, int i3) {
                byte b = r4;
                ee[] eeVarArr2 = eeVarArr;
                gk2 gk2Var2 = gk2Var;
                rvc rvcVar2 = rvcVar;
                switch (b) {
                    case 0:
                        rvcVar2.a(Boolean.TRUE, Boolean.valueOf(gk2Var2.b()));
                        ee eeVar3 = eeVarArr2[0];
                        if (eeVar3 != null) {
                            eeVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        rvcVar2.a(Boolean.FALSE, Boolean.valueOf(gk2Var2.b()));
                        ee eeVar4 = eeVarArr2[0];
                        if (eeVar4 != null) {
                            eeVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(on6.M0(2131752564, null), new wd() {
            @Override
            public final void p(ee eeVar2, int i3) {
                byte b = r4;
                ee[] eeVarArr2 = eeVarArr;
                gk2 gk2Var2 = gk2Var;
                rvc rvcVar2 = rvcVar;
                switch (b) {
                    case 0:
                        rvcVar2.a(Boolean.TRUE, Boolean.valueOf(gk2Var2.b()));
                        ee eeVar3 = eeVarArr2[0];
                        if (eeVar3 != null) {
                            eeVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        rvcVar2.a(Boolean.FALSE, Boolean.valueOf(gk2Var2.b()));
                        ee eeVar4 = eeVarArr2[0];
                        if (eeVar4 != null) {
                            eeVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        eeVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, k21 k21Var, TLRPC.WebPage webPage, f6c f6cVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!cm.F1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!l21.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = l21.d(str, z);
            bi2 bi2Var = new bi2(context, str, j, z2, k21Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
            String M0 = on6.M0(2131747385, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = j6c.d5;
            m7c.X(textView, i, f6cVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(cm.M(14.0f), cm.M(12.0f), cm.M(14.0f), cm.M(12.0f));
            ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i, f6cVar)));
            i7c K = m7c.K(0.06f, i);
            textView.setBackground(Y);
            m7c.j(textView, Y, K, null, f6cVar);
            LinearLayout k = le9.k(context, 1);
            k.addView(textView, zdf.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = mjd.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                mjd mjdVar = new mjd(context, f6cVar);
                mjdVar.setWebPage(webPage);
                k.addView(mjdVar, zdf.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(k);
            eeVar.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
            alertDialog$Builder.j(on6.M0(2131747423, null), new l0(bi2Var, (byte) 16));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.o();
            return;
        }
        Uri parse = Uri.parse(str);
        if (j == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$")) {
            z6 = true;
        } else {
            z6 = false;
        }
        l21.t(context, parse, z5, z2, z6, k21Var, null, false, true, false, false);
    }

    public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ?? r5;
        Context context = eVar.getContext();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        mi6 mi6Var = new mi6(context, null);
        v18.i(mi6Var);
        m7c.X(mi6Var, j6c.d5, null);
        m7c.G(mi6Var, j6c.Rc, null);
        mi6Var.setTextSize(1, 16.0f);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        mi6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.K = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.s(cm.M(18.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(20.0f));
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(xf0Var, zdf.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        m7c.W(t3bVar, j6c.y8, null);
        t3bVar.setTextSize(20);
        t3bVar.setTypeface(cm.o());
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t3bVar.setGravity(i3 | 16);
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.l(user.first_name, false);
        if (user.scam) {
            t3bVar.i(j6c.d1);
        } else if (user.fake) {
            t3bVar.i(j6c.e1);
        } else if (user.verified) {
            Drawable e = y40.e(context, 2131232830);
            int i11 = j6c.t9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.x(t3bVar, e, i11, null, mode);
            Drawable e2 = y40.e(context, 2131232831);
            m7c.x(t3bVar, e2, j6c.u9, null, mode);
            t3bVar.i(new pq2(e, e2));
        }
        TextView textView = new TextView(context);
        m7c.X(textView, j6c.g5, null);
        wz8.x(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new oe(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(on6.M0(2131748010, null).concat("  "));
        mq2 mq2Var = new mq2(2131230878, 0);
        mq2Var.n = 1;
        mq2Var.c(cm.M(10.0f));
        valueOf.setSpan(mq2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = on6.a0;
        if (z) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i12 = i5 | 48;
        int i13 = 76;
        if (z) {
            i6 = 21;
        } else {
            i6 = 76;
        }
        float f = i6;
        if (z) {
            i7 = 76;
        } else {
            i7 = 21;
        }
        frameLayout.addView(t3bVar, zdf.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = on6.a0;
        if (z2) {
            i8 = 5;
        } else {
            i8 = 3;
        }
        int i14 = i8 | 48;
        if (z2) {
            i9 = 21;
        } else {
            i9 = 76;
        }
        float f2 = i9;
        if (!z2) {
            i13 = 21;
        }
        frameLayout.addView(textView, zdf.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (on6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(mi6Var, zdf.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (muc.B(user)) {
            ld0Var.p = 0.8f;
            ld0Var.f(12);
            r5 = 0;
            xf0Var.m(null, null, ld0Var, user);
        } else {
            r5 = 0;
            ld0Var.p = 1.0f;
            eVar.getCurrentAccount();
            ld0Var.q(user);
            xf0Var.g(user, ld0Var);
        }
        alertDialog$Builder.j(on6.M0(2131744439, r5), new pe(runnable, (byte) 0));
        alertDialog$Builder.g(on6.M0(2131752564, r5), r5);
        eVar.showDialog(eeVar, false, new qe(runnable2, (byte) 0));
        mi6Var.setText(cm.Q2(on6.M0(2131752871, r5), -1, 0, new re(eeVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static sud o(Activity activity, lr7 lr7Var, f6c f6cVar) {
        if (activity == null) {
            return null;
        }
        sud sudVar = new sud(activity, f6cVar);
        Object obj = sudVar.b;
        ((jz0) obj).x0 = false;
        s48 s48Var = new s48(activity, f6cVar);
        s48Var.setTextOffset(cm.M(10.0f));
        s48Var.setItemCount(5);
        s48 s48Var2 = new s48(activity, f6cVar);
        s48Var2.setItemCount(5);
        s48Var2.setTextOffset(-cm.M(10.0f));
        s48 s48Var3 = new s48(activity, f6cVar);
        s48Var3.setItemCount(5);
        s48Var3.setTextOffset(-cm.M(24.0f));
        vi viVar = new vi(activity, s48Var, s48Var2, s48Var3, (byte) 6);
        viVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        viVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(on6.M0(2131752091, null));
        nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        ac acVar = new ac(activity, (byte) 7);
        linearLayout.addView(s48Var, zdf.l(0.25f, 0, 270));
        s48Var.setMinValue(1);
        s48Var.setMaxValue(31);
        s48Var.setWrapSelectorWheel(false);
        s48Var.setFormatter(new wg((byte) 12));
        mg mgVar = new mg(s48Var, s48Var2, s48Var3, (byte) 2);
        s48Var.setOnValueChangedListener(mgVar);
        s48Var2.setMinValue(0);
        s48Var2.setMaxValue(11);
        s48Var2.setWrapSelectorWheel(false);
        linearLayout.addView(s48Var2, zdf.l(0.5f, 0, 270));
        s48Var2.setFormatter(new wg((byte) 13));
        s48Var2.setOnValueChangedListener(mgVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        s48Var3.setMinValue(i);
        s48Var3.setMaxValue(i2);
        s48Var3.setWrapSelectorWheel(false);
        s48Var3.setFormatter(new wg((byte) 14));
        linearLayout.addView(s48Var3, zdf.l(0.25f, 0, 270));
        s48Var3.setOnValueChangedListener(mgVar);
        s48Var.setValue(31);
        s48Var2.setValue(12);
        s48Var3.setValue(i2);
        b(s48Var, s48Var2, s48Var3);
        acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        acVar.setGravity(17);
        m7c.X(acVar, j6c.Bi, f6cVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cm.o());
        acVar.setText(on6.M0(2131748750, null));
        int M = cm.M(8.0f);
        int i3 = j6c.xi;
        int u0 = j6c.u0(i3, f6cVar);
        int i4 = j6c.zi;
        int u02 = j6c.u0(i4, f6cVar);
        w2a g0 = j6c.g0(M, M, M, M, u0, u02, u02);
        i7c M2 = m7c.M(i3);
        i7c M3 = m7c.M(i4);
        acVar.setBackground(g0);
        m7c.j(acVar, g0, M2, M3, f6cVar);
        viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new sg(s48Var, s48Var2, s48Var3, calendar, lr7Var, sudVar, (byte) 2));
        ((jz0) obj).Q = viVar;
        return sudVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, k21 k21Var, TLRPC.WebPage webPage, f6c f6cVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof zw1) {
                j = ((zw1) eVar).B8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, k21Var, webPage, f6cVar);
        }
    }

    public static void p(e eVar, TLRPC.User user, boolean z) {
        String M0;
        String a0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (eVar.getParentActivity() != null && user != null && !muc.z(user) && ztc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = on6.M0(2131743131, null);
                a0 = on6.a0("VideoCallAlert", null, 2131743132, muc.r(user));
            } else {
                M0 = on6.M0(2131752606, null);
                a0 = on6.a0("CallAlert", null, 2131752607, muc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            v18.i(textView);
            m7c.X(textView, j6c.d5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (on6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(cm.V2(a0));
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.s(cm.M(12.0f));
            ld0Var.p = 1.0f;
            eVar.getCurrentAccount();
            ld0Var.q(user);
            xf0 xf0Var = new xf0(parentActivity);
            xf0Var.setRoundRadius(cm.M(20.0f));
            xf0Var.g(user, ld0Var);
            if (on6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(xf0Var, zdf.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            nk4.w(textView2, j6c.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (on6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = on6.a0;
            if (z2) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i7 = i4 | 48;
            int i8 = 76;
            if (z2) {
                i5 = 21;
            } else {
                i5 = 76;
            }
            float f = i5;
            if (!z2) {
                i8 = 21;
            }
            frameLayout.addView(textView2, zdf.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (on6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, zdf.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(on6.M0(2131752609, null), new wh(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, f6c f6cVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = ep7.s1(i).l3;
        if ((i2 & 1) != 0) {
            y40.t(null, 2131748368, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            y40.t(null, 2131748370, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            y40.t(null, 2131748366, arrayList, 3, arrayList2);
        }
        arrayList.add(on6.M0(2131748369, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        alertDialog$Builder.a.V = on6.M0(2131748367, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ji9 ji9Var = new ji9(activity, f6cVar);
            ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            ji9Var.setTag(Integer.valueOf(i3));
            a(ji9Var, j6c.a7, j6c.y5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (hwa.k0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ji9Var.b(charSequence, z2);
            int i4 = j6c.c6;
            w2a c0 = j6c.c0(j6c.v0(null, i4, false), 2, -1);
            i7c M = m7c.M(i4);
            ji9Var.setBackground(c0);
            m7c.j(ji9Var, c0, null, M, null);
            linearLayout.addView(ji9Var);
            ji9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        }
        ee o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.jr7 r37, defpackage.f6c r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, jr7, f6c):void");
    }

    public static void q0(int i, f6c f6cVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, eVar.getParentActivity());
            String M0 = on6.M0(2131743438, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            if (i == 1) {
                eeVar.X = on6.M0(2131751046, null);
            } else if (i == 2) {
                eeVar.X = on6.M0(2131751058, null);
            } else if (i == 3) {
                eeVar.X = on6.M0(2131751052, null);
            } else if (i == 4) {
                eeVar.X = on6.M0(2131751045, null);
            } else if (i == 5) {
                eeVar.X = on6.M0(2131751057, null);
            } else if (i == 6) {
                eeVar.X = on6.M0(2131751051, null);
            } else if (i == 7) {
                eeVar.X = on6.M0(2131751049, null);
            } else if (i == 8) {
                eeVar.X = on6.M0(2131751050, null);
            } else if (i == 9) {
                eeVar.X = on6.M0(2131751041, null);
            } else if (i == 10) {
                eeVar.X = on6.M0(2131751053, null);
            } else if (i == 11) {
                eeVar.X = on6.M0(2131751042, null);
            } else if (i == 12) {
                eeVar.X = on6.M0(2131751054, null);
            } else if (i == 13) {
                eeVar.X = on6.M0(2131751039, null);
            } else if (i == 14) {
                eeVar.X = on6.M0(2131751040, null);
            } else if (i == 15) {
                eeVar.X = on6.M0(2131751047, null);
            } else if (i == 16) {
                eeVar.X = on6.M0(2131751048, null);
            } else if (i == 17) {
                eeVar.X = on6.M0(2131751059, null);
            } else if (i == 18) {
                eeVar.X = on6.M0(2131751060, null);
            } else if (i == 19) {
                eeVar.X = on6.M0(2131751055, null);
            } else if (i == 20) {
                eeVar.X = on6.M0(2131751056, null);
            } else if (i == 21) {
                eeVar.X = on6.M0(2131751043, null);
            } else if (i == 22) {
                eeVar.X = on6.M0(2131751044, null);
            }
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            eVar.showDialog(eeVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, jr7 jr7Var) {
        f6c f6cVar;
        if (eVar != null) {
            f6cVar = eVar.getResourceProvider();
        } else {
            f6cVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, jr7Var, f6cVar);
    }

    public static ee r0(e eVar, String str, String str2, f6c f6cVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            ee eeVar = L(eVar.getParentActivity(), str, str2, null, null, f6cVar).a;
            eVar.showDialog(eeVar);
            return eeVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.jr7 r53, final defpackage.f6c r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, jr7, f6c):void");
    }

    public static ee s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        ee M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            m7c.X(textView, j6c.k7, null);
        }
        return M;
    }

    public static ee t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, f6c f6cVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = ep7.s1(ztc.w0).c4;
        final String p = t38.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = ny6.f("color_", p, sharedPreferences, -16776961);
            } else if (gl3.y(j)) {
                i2 = sharedPreferences.getInt("GroupLed", -16776961);
            } else {
                i2 = sharedPreferences.getInt("MessagesLed", -16776961);
            }
        } else if (i == 1) {
            i2 = sharedPreferences.getInt("MessagesLed", -16776961);
        } else if (i == 0) {
            i2 = sharedPreferences.getInt("GroupLed", -16776961);
        } else if (i == 3) {
            i2 = sharedPreferences.getInt("StoriesLed", -16776961);
        } else if (i != 5 && i != 4) {
            i2 = sharedPreferences.getInt("ChannelLed", -16776961);
        } else {
            i2 = sharedPreferences.getInt("ReactionsLed", -16776961);
        }
        LinearLayout m = nk4.m(activity, 1);
        String[] strArr = {on6.M0(2131751971, null), on6.M0(2131751976, null), on6.M0(2131751965, null), on6.M0(2131751977, null), on6.M0(2131751978, null), on6.M0(2131751979, null), on6.M0(2131751967, null), on6.M0(2131751972, null), on6.M0(2131751966, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            ji9 ji9Var = new ji9(activity, f6cVar);
            ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            ji9Var.setTag(Integer.valueOf(i4));
            int i5 = h3c.e[i4];
            ji9Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == h3c.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            ji9Var.b(str, z);
            m.addView(ji9Var);
            ji9Var.setOnClickListener(new ig(m, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        String M0 = on6.M0(2131748671, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(on6.M0(2131745148, null), new wd() {
            @Override
            public final void p(ee eeVar2, int i6) {
                SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(y40.i("color_", p), iArr2[0]);
                    t38.n(ztc.w0).f(j3, j2);
                } else {
                    int i8 = i;
                    if (i8 == 1) {
                        edit.putInt("MessagesLed", iArr2[0]);
                    } else if (i8 == 0) {
                        edit.putInt("GroupLed", iArr2[0]);
                    } else if (i8 == 3) {
                        edit.putInt("StoriesLed", iArr2[0]);
                    } else if (i8 != 5 && i8 != 4) {
                        edit.putInt("ChannelLed", iArr2[0]);
                    } else {
                        edit.putInt("ReactionLed", iArr2[0]);
                    }
                    t38.n(ztc.w0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(on6.M0(2131748670, null), new gg(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(on6.M0(2131751559, null), new n(p, runnable, (byte) 5));
        }
        return eeVar;
    }

    public static void t0(String str, e eVar) {
        Context context;
        if (str == null) {
            return;
        }
        if (eVar != null && eVar.getParentActivity() != null) {
            context = eVar.getParentActivity();
        } else {
            context = a.b;
        }
        Toast.makeText(context, str, 1).show();
    }

    public static void u(e eVar, String str, String str2, String str3) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = on6.M0(2131751747, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.a0("ContactNotRegistered", null, 2131751748, gz2.m(0, str, str2));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131748859, null), new vf((byte) 0, str3, eVar));
        eVar.showDialog(eeVar);
    }

    public static ee u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = on6.M0(2131689472, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = str;
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        if (z) {
            alertDialog$Builder.g(on6.M0(2131743343, null), new lh(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final lr7 lr7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = j6c.F5;
        alertDialog$Builder.l(2131624137, 72, j6c.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.X = cm.V2(on6.M0(2131751733, null));
        alertDialog$Builder.j(on6.M0(2131751732, null), new wd() {
            @Override
            public final void p(ee eeVar, int i2) {
                byte b = r2;
                lr7 lr7Var2 = lr7Var;
                switch (b) {
                    case 0:
                        lr7Var2.a(1);
                        return;
                    default:
                        lr7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(on6.M0(2131751731, null), new wd() {
            @Override
            public final void p(ee eeVar, int i2) {
                byte b = r2;
                lr7 lr7Var2 = lr7Var;
                switch (b) {
                    case 0:
                        lr7Var2.a(1);
                        return;
                    default:
                        lr7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(s48 s48Var, s48 s48Var2, s48 s48Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, s48Var2.getValue());
        calendar.set(1, s48Var3.getValue());
        s48Var.setMinValue(1);
        s48Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, xf xfVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final s48 s48Var = new s48(context, null);
        final s48 s48Var2 = new s48(context, null);
        final s48 s48Var3 = new s48(context, null);
        linearLayout.addView(s48Var2, zdf.l(0.3f, 0, -2));
        s48Var2.setOnScrollListener(new p48() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                s48 s48Var4 = s48Var3;
                s48 s48Var5 = s48Var;
                s48 s48Var6 = s48Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                }
            }
        });
        s48Var.setMinValue(0);
        s48Var.setMaxValue(11);
        linearLayout.addView(s48Var, zdf.l(0.3f, 0, -2));
        s48Var.setFormatter(new pd3((byte) 23));
        s48Var.setOnValueChangedListener(new mg(s48Var2, s48Var, s48Var3, (byte) 0));
        s48Var.setOnScrollListener(new p48() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                s48 s48Var4 = s48Var3;
                s48 s48Var5 = s48Var;
                s48 s48Var6 = s48Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        s48Var3.setMinValue(i + i7);
        s48Var3.setMaxValue(i2 + i7);
        s48Var3.setValue(i7 + i3);
        linearLayout.addView(s48Var3, zdf.l(0.4f, 0, -2));
        s48Var3.setOnValueChangedListener(new mg(s48Var2, s48Var, s48Var3, (byte) 1));
        s48Var3.setOnScrollListener(new p48() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                s48 s48Var4 = s48Var3;
                s48 s48Var5 = s48Var;
                s48 s48Var6 = s48Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            ek.d(s48Var6, s48Var5, s48Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(s48Var2, s48Var, s48Var3);
        if (z) {
            d(s48Var2, s48Var, s48Var3);
        }
        if (i4 != -1) {
            s48Var2.setValue(i4);
            s48Var.setValue(i5);
            s48Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(on6.M0(2131745148, null), new ng(z, s48Var2, s48Var, s48Var3, xfVar));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, ck ckVar) {
        Object obj;
        int i;
        if (context == null) {
            return;
        }
        int v0 = j6c.v0(null, j6c.d5, false);
        int v02 = j6c.v0(null, j6c.b5, false);
        j6c.v0(null, j6c.sj, false);
        j6c.v0(null, j6c.wj, false);
        j6c.v0(null, j6c.y8, false);
        j6c.v0(null, j6c.A8, false);
        j6c.v0(null, j6c.c6, false);
        int v03 = j6c.v0(null, j6c.Bi, false);
        int v04 = j6c.v0(null, j6c.xi, false);
        int v05 = j6c.v0(null, j6c.zi, false);
        sud sudVar = new sud(context, (f6c) null);
        Object obj2 = sudVar.b;
        ((jz0) obj2).x0 = false;
        s48 s48Var = new s48(context, null);
        s48Var.setTextColor(v0);
        s48Var.setTextOffset(cm.M(10.0f));
        s48Var.setItemCount(5);
        s48 s48Var2 = new s48(context, null);
        s48Var2.setItemCount(5);
        s48Var2.setTextColor(v0);
        s48Var2.setTextOffset(-cm.M(10.0f));
        s48 s48Var3 = new s48(context, null);
        s48Var3.setItemCount(5);
        s48Var3.setTextColor(v0);
        s48Var3.setTextOffset(-cm.M(34.0f));
        vi viVar = new vi(context, s48Var, s48Var2, s48Var3, (byte) 2);
        viVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        viVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        ac acVar = new ac(context, (byte) 2);
        linearLayout.addView(s48Var, zdf.l(0.5f, 0, 270));
        s48Var.setMinValue(0);
        s48Var.setMaxValue(365);
        s48Var.setWrapSelectorWheel(false);
        s48Var.setFormatter(new pd3((byte) 26));
        df dfVar = new df(s48Var, s48Var2, s48Var3, (byte) 1);
        s48Var.setOnValueChangedListener(dfVar);
        s48Var2.setMinValue(0);
        s48Var2.setMaxValue(23);
        linearLayout.addView(s48Var2, zdf.l(0.2f, 0, 270));
        s48Var2.setFormatter(new pd3((byte) 27));
        s48Var2.setOnValueChangedListener(dfVar);
        s48Var3.setMinValue(0);
        s48Var3.setMaxValue(59);
        s48Var3.setValue(0);
        s48Var3.setFormatter(new pd3((byte) 28));
        linearLayout.addView(s48Var3, zdf.l(0.3f, 0, 270));
        s48Var3.setOnValueChangedListener(dfVar);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            obj = obj2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            i = v04;
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                s48Var3.setValue(calendar.get(12));
                s48Var2.setValue(calendar.get(11));
                s48Var.setValue(timeInMillis);
            }
        } else {
            obj = obj2;
            i = v04;
        }
        g(null, null, 0L, 0L, 0, s48Var, s48Var2, s48Var3);
        acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(cm.o());
        int M = cm.M(8.0f);
        acVar.setBackgroundDrawable(j6c.g0(M, M, M, M, i, v05, v05));
        acVar.setText(str2);
        viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new sg(s48Var, s48Var2, s48Var3, calendar, ckVar, sudVar, (byte) 0));
        jz0 jz0Var = (jz0) obj;
        jz0Var.Q = viVar;
        jz0Var.show();
        jz0Var.n0(v02);
        jz0Var.E(v02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.ug7 r51, final android.util.SparseArray[] r52, final defpackage.pg7 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.ko1 r58, final defpackage.f6c r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, ug7, android.util.SparseArray[], pg7, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, ko1, f6c):void");
    }

    public static ee z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = on6.M0(2131748399, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131748400, null);
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131748402, null), new le(launchActivity, (byte) 2));
        return eeVar;
    }
}
