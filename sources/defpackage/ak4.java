package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
public final class ak4 extends rb9 implements tue {
    public static final yj4[] n3 = {new yj4(2131232719, 2131744930, new TLObject(), 0), new yj4(2131232718, 2131744933, new TLObject(), 2), new yj4(2131232717, 2131744937, new TLObject(), 1), new yj4(2131232720, 2131744928, new TLObject(), 3), new yj4(2131232722, 2131744925, new TLObject(), 5)};
    public static final Pattern o3 = Pattern.compile("20[0-9]{1,2}");
    public static final Pattern p3 = Pattern.compile("(\\w{3,}) ([0-9]{0,4})");
    public static final Pattern q3 = Pattern.compile("([0-9]{0,4}) (\\w{2,})");
    public static final Pattern r3 = Pattern.compile("^([0-9]{1,4})(\\.| |/|\\-)([0-9]{1,4})$");
    public static final Pattern s3 = Pattern.compile("^([0-9]{1,2})(\\.| |/|\\-)([0-9]{1,2})(\\.| |/|\\-)([0-9]{1,4})$");
    public static final int[] t3 = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    public final ArrayList i3;
    public final ArrayList j3;
    public final wf2 k3;
    public boolean l3;
    public final vj4 m3;

    public ak4(Context context, wue wueVar) {
        super(context, wueVar);
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = true;
        this.m3 = new vj4(this, (byte) 0);
        wf2 wf2Var = new wf2(this, (byte) 2, false);
        this.k3 = wf2Var;
        wf2Var.i1(0);
        setLayoutManager(wf2Var);
        setAdapter(new xc(this, (byte) 9));
        i(new di3((byte) 3));
        setItemAnimator(new ad3());
        setWillNotDraw(false);
        setHideIfEmpty(false);
        setSelectorRadius(pm.M(28.0f));
        bwe.l(this, 20, ave.c6, wueVar);
    }

    public static void I1(int i, int i2, ArrayList arrayList) {
        int i3 = i2;
        if (i3 >= 0 && i3 < 12 && i >= 0 && i < t3[i3]) {
            int i4 = Calendar.getInstance().get(1);
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance();
            int i5 = i4;
            while (i5 >= 2013) {
                if (i3 != 1 || i != 28 || gregorianCalendar.isLeapYear(i5)) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(i5, i3, i + 1, 0, 0, 0);
                    long timeInMillis2 = calendar.getTimeInMillis();
                    if (timeInMillis2 <= timeInMillis) {
                        calendar.set(i5, i2, i + 2, 0, 0, 0);
                        long timeInMillis3 = calendar.getTimeInMillis() - 1;
                        if (i5 == i4) {
                            arrayList.add(new wj4(timeInMillis2, timeInMillis3, rf6.D0().p0().format(timeInMillis2)));
                        } else {
                            arrayList.add(new wj4(timeInMillis2, timeInMillis3, rf6.D0().C0().format(timeInMillis2)));
                        }
                    }
                }
                i5--;
                i3 = i2;
            }
        }
    }

    public static void J1(int i, int i2, ArrayList arrayList) {
        int i3 = Calendar.getInstance().get(1);
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (i2 >= 2013 && i2 <= i3) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(i2, i, 1, 0, 0, 0);
            long timeInMillis2 = calendar.getTimeInMillis();
            if (timeInMillis2 <= timeInMillis) {
                calendar.add(2, 1);
                arrayList.add(new wj4(timeInMillis2, calendar.getTimeInMillis() - 1, rf6.D0().u0().format(timeInMillis2)));
            }
        }
    }

    public static void K1(String str, ArrayList arrayList) {
        arrayList.clear();
        if (str != null) {
            String trim = str.trim();
            if (trim.length() >= 3) {
                if (!rf6.M0(2131745237, null).toLowerCase().startsWith(trim) && !"today".startsWith(trim)) {
                    if (!rf6.M0(2131745236, null).toLowerCase().startsWith(trim) && !"yesterday".startsWith(trim)) {
                        Calendar calendar = Calendar.getInstance();
                        int i = -1;
                        if (trim.length() > 3) {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE", Locale.ENGLISH);
                            for (int i2 = 0; i2 < 7; i2++) {
                                calendar.set(7, i2);
                                if (rf6.D0().A0().format(calendar.getTime()).toLowerCase().startsWith(trim) || simpleDateFormat.format(calendar.getTime()).toLowerCase().startsWith(trim)) {
                                    i = i2;
                                    break;
                                }
                            }
                        }
                        if (i >= 0) {
                            Calendar calendar2 = Calendar.getInstance();
                            long timeInMillis = calendar2.getTimeInMillis();
                            calendar2.set(7, i);
                            if (calendar2.getTimeInMillis() > timeInMillis) {
                                calendar2.setTimeInMillis(calendar2.getTimeInMillis() - 604800000);
                            }
                            int i3 = calendar2.get(1);
                            int i4 = calendar2.get(2);
                            int i5 = calendar2.get(5);
                            calendar2.set(i3, i4, i5, 0, 0, 0);
                            long timeInMillis2 = calendar2.getTimeInMillis();
                            calendar2.set(i3, i4, i5 + 1, 0, 0, 0);
                            arrayList.add(new wj4(timeInMillis2, calendar2.getTimeInMillis() - 1, rf6.D0().A0().format(timeInMillis2)));
                            return;
                        }
                        Matcher matcher = r3.matcher(trim);
                        if (matcher.matches()) {
                            String group = matcher.group(1);
                            String group2 = matcher.group(3);
                            int parseInt = Integer.parseInt(group);
                            int parseInt2 = Integer.parseInt(group2);
                            if (parseInt > 0 && parseInt <= 31) {
                                if (parseInt2 >= 2013 && parseInt <= 12) {
                                    J1(parseInt - 1, parseInt2, arrayList);
                                    return;
                                } else if (parseInt2 <= 12) {
                                    I1(parseInt - 1, parseInt2 - 1, arrayList);
                                    return;
                                } else {
                                    return;
                                }
                            } else if (parseInt >= 2013 && parseInt2 <= 12) {
                                J1(parseInt2 - 1, parseInt, arrayList);
                                return;
                            } else {
                                return;
                            }
                        }
                        Matcher matcher2 = s3.matcher(trim);
                        if (matcher2.matches()) {
                            String group3 = matcher2.group(1);
                            String group4 = matcher2.group(3);
                            String group5 = matcher2.group(5);
                            if (matcher2.group(2).equals(matcher2.group(4))) {
                                int parseInt3 = Integer.parseInt(group3);
                                int parseInt4 = Integer.parseInt(group4) - 1;
                                int parseInt5 = Integer.parseInt(group5);
                                if (parseInt5 >= 10 && parseInt5 <= 99) {
                                    parseInt5 += 2000;
                                }
                                int i6 = parseInt5;
                                int i7 = Calendar.getInstance().get(1);
                                int i8 = parseInt3 - 1;
                                if (parseInt4 >= 0 && parseInt4 < 12 && i8 >= 0 && i8 < t3[parseInt4] && i6 >= 2013 && i6 <= i7) {
                                    Calendar calendar3 = Calendar.getInstance();
                                    calendar3.set(i6, parseInt4, parseInt3, 0, 0, 0);
                                    long timeInMillis3 = calendar3.getTimeInMillis();
                                    calendar3.set(i6, parseInt4, parseInt3 + 1, 0, 0, 0);
                                    arrayList.add(new wj4(timeInMillis3, calendar3.getTimeInMillis() - 1, rf6.D0().C0().format(timeInMillis3)));
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (o3.matcher(trim).matches()) {
                            int intValue = Integer.valueOf(trim).intValue();
                            int i9 = Calendar.getInstance().get(1);
                            if (intValue < 2013) {
                                while (i9 >= 2013) {
                                    Calendar calendar4 = Calendar.getInstance();
                                    calendar4.set(i9, 0, 1, 0, 0, 0);
                                    long timeInMillis4 = calendar4.getTimeInMillis();
                                    calendar4.set(i9 + 1, 0, 1, 0, 0, 0);
                                    arrayList.add(new wj4(timeInMillis4, calendar4.getTimeInMillis() - 1, Integer.toString(i9)));
                                    i9--;
                                }
                                return;
                            } else if (intValue <= i9) {
                                Calendar calendar5 = Calendar.getInstance();
                                calendar5.set(intValue, 0, 1, 0, 0, 0);
                                long timeInMillis5 = calendar5.getTimeInMillis();
                                calendar5.set(intValue + 1, 0, 1, 0, 0, 0);
                                arrayList.add(new wj4(timeInMillis5, calendar5.getTimeInMillis() - 1, Integer.toString(intValue)));
                                return;
                            } else {
                                return;
                            }
                        } else {
                            Matcher matcher3 = p3.matcher(trim);
                            if (matcher3.matches()) {
                                String group6 = matcher3.group(1);
                                String group7 = matcher3.group(2);
                                int L1 = L1(group6);
                                if (L1 >= 0) {
                                    int intValue2 = Integer.valueOf(group7).intValue();
                                    if (intValue2 > 0 && intValue2 <= 31) {
                                        I1(intValue2 - 1, L1, arrayList);
                                        return;
                                    } else if (intValue2 >= 2013) {
                                        J1(L1, intValue2, arrayList);
                                        return;
                                    }
                                }
                            }
                            Matcher matcher4 = q3.matcher(trim);
                            if (matcher4.matches()) {
                                String group8 = matcher4.group(1);
                                int L12 = L1(matcher4.group(2));
                                if (L12 >= 0) {
                                    int intValue3 = Integer.valueOf(group8).intValue();
                                    if (intValue3 > 0 && intValue3 <= 31) {
                                        I1(intValue3 - 1, L12, arrayList);
                                        return;
                                    } else if (intValue3 >= 2013) {
                                        J1(L12, intValue3, arrayList);
                                    }
                                }
                            }
                            if (!TextUtils.isEmpty(trim) && trim.length() > 2) {
                                int L13 = L1(trim);
                                long timeInMillis6 = Calendar.getInstance().getTimeInMillis();
                                if (L13 >= 0) {
                                    for (int i10 = Calendar.getInstance().get(1); i10 >= 2013; i10--) {
                                        Calendar calendar6 = Calendar.getInstance();
                                        calendar6.set(i10, L13, 1, 0, 0, 0);
                                        long timeInMillis7 = calendar6.getTimeInMillis();
                                        if (timeInMillis7 <= timeInMillis6) {
                                            calendar6.add(2, 1);
                                            arrayList.add(new wj4(timeInMillis7, calendar6.getTimeInMillis() - 1, rf6.D0().u0().format(timeInMillis7)));
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    Calendar calendar7 = Calendar.getInstance();
                    int i11 = calendar7.get(1);
                    int i12 = calendar7.get(2);
                    int i13 = calendar7.get(5);
                    calendar7.set(i11, i12, i13, 0, 0, 0);
                    calendar7.set(i11, i12, i13 + 1, 0, 0, 0);
                    arrayList.add(new wj4(calendar7.getTimeInMillis() - 86400000, calendar7.getTimeInMillis() - 86400001, rf6.M0(2131745236, null)));
                    return;
                }
                Calendar calendar8 = Calendar.getInstance();
                int i14 = calendar8.get(1);
                int i15 = calendar8.get(2);
                int i16 = calendar8.get(5);
                calendar8.set(i14, i15, i16, 0, 0, 0);
                long timeInMillis8 = calendar8.getTimeInMillis();
                calendar8.set(i14, i15, i16 + 1, 0, 0, 0);
                arrayList.add(new wj4(timeInMillis8, calendar8.getTimeInMillis() - 1, rf6.M0(2131745237, null)));
            }
        }
    }

    public static int L1(String str) {
        String[] strArr = {rf6.M0(2131748728, null).toLowerCase(), rf6.M0(2131750752, null).toLowerCase(), rf6.M0(2131748289, null).toLowerCase(), rf6.M0(2131754126, null).toLowerCase(), rf6.M0(2131748268, null).toLowerCase(), rf6.M0(2131748706, null).toLowerCase(), rf6.M0(2131748708, null).toLowerCase(), rf6.M0(2131753849, null).toLowerCase(), rf6.M0(2131745088, null).toLowerCase(), rf6.M0(2131747362, null).toLowerCase(), rf6.M0(2131747367, null).toLowerCase(), rf6.M0(2131751528, null).toLowerCase()};
        String[] strArr2 = new String[12];
        Calendar calendar = Calendar.getInstance();
        for (int i = 1; i <= 12; i++) {
            calendar.set(0, 0, 0, 0, 0, 0);
            calendar.set(2, i);
            strArr2[i - 1] = calendar.getDisplayName(2, 2, Locale.ENGLISH).toLowerCase();
        }
        for (int i2 = 0; i2 < 12; i2++) {
            if (strArr2[i2].startsWith(str) || strArr[i2].startsWith(str)) {
                return i2;
            }
        }
        return -1;
    }

    public final void M1(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        String m;
        ArrayList arrayList3 = this.j3;
        arrayList3.clear();
        ArrayList arrayList4 = this.i3;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof s8d) {
                    s8d s8dVar = (s8d) obj;
                    if (zhf.h(zhf.w0).f().id == s8dVar.id) {
                        m = rf6.M0(2131745430, null);
                    } else {
                        m = uv2.m(10, s8dVar.first_name, s8dVar.last_name);
                    }
                    yj4 yj4Var = new yj4(2131232721, 4, m);
                    yj4Var.f = s8dVar;
                    arrayList4.add(yj4Var);
                } else if (obj instanceof iqb) {
                    iqb iqbVar = (iqb) obj;
                    String str = iqbVar.title;
                    if (str.length() > 12) {
                        str = str.substring(0, 10).concat("...");
                    }
                    yj4 yj4Var2 = new yj4(2131232721, 4, str);
                    yj4Var2.f = iqbVar;
                    arrayList4.add(yj4Var2);
                }
            }
        }
        if (arrayList2 != null) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                wj4 wj4Var = (wj4) arrayList2.get(i2);
                yj4 yj4Var3 = new yj4(2131232716, 6, wj4Var.a);
                yj4Var3.g = wj4Var;
                arrayList4.add(yj4Var3);
            }
        }
        if (z) {
            arrayList4.add(new yj4(2131230999, 2131754103, null, 7));
        }
        if (getAdapter() != null) {
            t41 t41Var = new t41((Object) getAdapter(), (byte) 6, false);
            f48.a(this.m3, true).b(t41Var);
            if (!arrayList4.isEmpty() && t41Var.b) {
                this.k3.g1(0, 0);
            }
        }
    }

    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Y6));
        arrayList.add(new dwe(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Z6));
        return arrayList;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.l3) {
            canvas.drawRect(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), ave.h0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        for (int i = 0; i < getCachedChildCount(); i++) {
            View S = S(i);
            if (S instanceof xj4) {
                ((xj4) S).updateColors();
            }
        }
        for (int i2 = 0; i2 < getAttachedScrapChildCount(); i2++) {
            View R = R(i2);
            if (R instanceof xj4) {
                ((xj4) R).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
