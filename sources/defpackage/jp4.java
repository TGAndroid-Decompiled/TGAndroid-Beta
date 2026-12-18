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
import org.telegram.tgnet.TLRPC;
public final class jp4 extends bn9 implements c6c {
    public static final hp4[] o3 = {new hp4(2131232718, 2131745005, new TLRPC.TL_inputMessagesFilterPhotoVideo(), 0), new hp4(2131232717, 2131745008, new TLRPC.TL_inputMessagesFilterUrl(), 2), new hp4(2131232716, 2131745012, new TLRPC.TL_inputMessagesFilterDocument(), 1), new hp4(2131232719, 2131745003, new TLRPC.TL_inputMessagesFilterMusic(), 3), new hp4(2131232721, 2131745000, new TLRPC.TL_inputMessagesFilterRoundVoice(), 5)};
    public static final Pattern p3 = Pattern.compile("20[0-9]{1,2}");
    public static final Pattern q3 = Pattern.compile("(\\w{3,}) ([0-9]{0,4})");
    public static final Pattern r3 = Pattern.compile("([0-9]{0,4}) (\\w{2,})");
    public static final Pattern s3 = Pattern.compile("^([0-9]{1,4})(\\.| |/|\\-)([0-9]{1,4})$");
    public static final Pattern t3 = Pattern.compile("^([0-9]{1,2})(\\.| |/|\\-)([0-9]{1,2})(\\.| |/|\\-)([0-9]{1,4})$");
    public static final int[] u3 = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    public final ArrayList j3;
    public final ArrayList k3;
    public final zi2 l3;
    public boolean m3;
    public final ep4 n3;

    public jp4(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.m3 = true;
        this.n3 = new ep4(this);
        zi2 zi2Var = new zi2((byte) 2, this, false);
        this.l3 = zi2Var;
        zi2Var.i1(0);
        setLayoutManager(zi2Var);
        setAdapter(new kz0(this, (byte) 3));
        i(new bt1((byte) 4));
        setItemAnimator(new pg3());
        setWillNotDraw(false);
        setHideIfEmpty(false);
        setSelectorRadius(cm.M(28.0f));
        m7c.l(this, 20, j6c.c6, f6cVar);
    }

    public static void G1(int i, int i2, ArrayList arrayList) {
        int i3 = i2;
        if (i3 >= 0 && i3 < 12 && i >= 0 && i < u3[i3]) {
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
                            arrayList.add(new fp4(timeInMillis2, timeInMillis3, on6.D0().p0().format(timeInMillis2)));
                        } else {
                            arrayList.add(new fp4(timeInMillis2, timeInMillis3, on6.D0().C0().format(timeInMillis2)));
                        }
                    }
                }
                i5--;
                i3 = i2;
            }
        }
    }

    public static void H1(int i, int i2, ArrayList arrayList) {
        int i3 = Calendar.getInstance().get(1);
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (i2 >= 2013 && i2 <= i3) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(i2, i, 1, 0, 0, 0);
            long timeInMillis2 = calendar.getTimeInMillis();
            if (timeInMillis2 <= timeInMillis) {
                calendar.add(2, 1);
                arrayList.add(new fp4(timeInMillis2, calendar.getTimeInMillis() - 1, on6.D0().u0().format(timeInMillis2)));
            }
        }
    }

    public static void I1(String str, ArrayList arrayList) {
        arrayList.clear();
        if (str != null) {
            String trim = str.trim();
            if (trim.length() >= 3) {
                if (!on6.M0(2131745312, null).toLowerCase().startsWith(trim) && !"today".startsWith(trim)) {
                    if (!on6.M0(2131745311, null).toLowerCase().startsWith(trim) && !"yesterday".startsWith(trim)) {
                        Calendar calendar = Calendar.getInstance();
                        int i = -1;
                        if (trim.length() > 3) {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE", Locale.ENGLISH);
                            for (int i2 = 0; i2 < 7; i2++) {
                                calendar.set(7, i2);
                                if (on6.D0().A0().format(calendar.getTime()).toLowerCase().startsWith(trim) || simpleDateFormat.format(calendar.getTime()).toLowerCase().startsWith(trim)) {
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
                            arrayList.add(new fp4(timeInMillis2, calendar2.getTimeInMillis() - 1, on6.D0().A0().format(timeInMillis2)));
                            return;
                        }
                        Matcher matcher = s3.matcher(trim);
                        if (matcher.matches()) {
                            String group = matcher.group(1);
                            String group2 = matcher.group(3);
                            int parseInt = Integer.parseInt(group);
                            int parseInt2 = Integer.parseInt(group2);
                            if (parseInt > 0 && parseInt <= 31) {
                                if (parseInt2 >= 2013 && parseInt <= 12) {
                                    H1(parseInt - 1, parseInt2, arrayList);
                                    return;
                                } else if (parseInt2 <= 12) {
                                    G1(parseInt - 1, parseInt2 - 1, arrayList);
                                    return;
                                } else {
                                    return;
                                }
                            } else if (parseInt >= 2013 && parseInt2 <= 12) {
                                H1(parseInt2 - 1, parseInt, arrayList);
                                return;
                            } else {
                                return;
                            }
                        }
                        Matcher matcher2 = t3.matcher(trim);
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
                                if (parseInt4 >= 0 && parseInt4 < 12 && i8 >= 0 && i8 < u3[parseInt4] && i6 >= 2013 && i6 <= i7) {
                                    Calendar calendar3 = Calendar.getInstance();
                                    calendar3.set(i6, parseInt4, parseInt3, 0, 0, 0);
                                    long timeInMillis3 = calendar3.getTimeInMillis();
                                    calendar3.set(i6, parseInt4, parseInt3 + 1, 0, 0, 0);
                                    arrayList.add(new fp4(timeInMillis3, calendar3.getTimeInMillis() - 1, on6.D0().C0().format(timeInMillis3)));
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (p3.matcher(trim).matches()) {
                            int intValue = Integer.valueOf(trim).intValue();
                            int i9 = Calendar.getInstance().get(1);
                            if (intValue < 2013) {
                                while (i9 >= 2013) {
                                    Calendar calendar4 = Calendar.getInstance();
                                    calendar4.set(i9, 0, 1, 0, 0, 0);
                                    long timeInMillis4 = calendar4.getTimeInMillis();
                                    calendar4.set(i9 + 1, 0, 1, 0, 0, 0);
                                    arrayList.add(new fp4(timeInMillis4, calendar4.getTimeInMillis() - 1, Integer.toString(i9)));
                                    i9--;
                                }
                                return;
                            } else if (intValue <= i9) {
                                Calendar calendar5 = Calendar.getInstance();
                                calendar5.set(intValue, 0, 1, 0, 0, 0);
                                long timeInMillis5 = calendar5.getTimeInMillis();
                                calendar5.set(intValue + 1, 0, 1, 0, 0, 0);
                                arrayList.add(new fp4(timeInMillis5, calendar5.getTimeInMillis() - 1, Integer.toString(intValue)));
                                return;
                            } else {
                                return;
                            }
                        } else {
                            Matcher matcher3 = q3.matcher(trim);
                            if (matcher3.matches()) {
                                String group6 = matcher3.group(1);
                                String group7 = matcher3.group(2);
                                int J1 = J1(group6);
                                if (J1 >= 0) {
                                    int intValue2 = Integer.valueOf(group7).intValue();
                                    if (intValue2 > 0 && intValue2 <= 31) {
                                        G1(intValue2 - 1, J1, arrayList);
                                        return;
                                    } else if (intValue2 >= 2013) {
                                        H1(J1, intValue2, arrayList);
                                        return;
                                    }
                                }
                            }
                            Matcher matcher4 = r3.matcher(trim);
                            if (matcher4.matches()) {
                                String group8 = matcher4.group(1);
                                int J12 = J1(matcher4.group(2));
                                if (J12 >= 0) {
                                    int intValue3 = Integer.valueOf(group8).intValue();
                                    if (intValue3 > 0 && intValue3 <= 31) {
                                        G1(intValue3 - 1, J12, arrayList);
                                        return;
                                    } else if (intValue3 >= 2013) {
                                        H1(J12, intValue3, arrayList);
                                    }
                                }
                            }
                            if (!TextUtils.isEmpty(trim) && trim.length() > 2) {
                                int J13 = J1(trim);
                                long timeInMillis6 = Calendar.getInstance().getTimeInMillis();
                                if (J13 >= 0) {
                                    for (int i10 = Calendar.getInstance().get(1); i10 >= 2013; i10--) {
                                        Calendar calendar6 = Calendar.getInstance();
                                        calendar6.set(i10, J13, 1, 0, 0, 0);
                                        long timeInMillis7 = calendar6.getTimeInMillis();
                                        if (timeInMillis7 <= timeInMillis6) {
                                            calendar6.add(2, 1);
                                            arrayList.add(new fp4(timeInMillis7, calendar6.getTimeInMillis() - 1, on6.D0().u0().format(timeInMillis7)));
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
                    arrayList.add(new fp4(calendar7.getTimeInMillis() - 86400000, calendar7.getTimeInMillis() - 86400001, on6.M0(2131745311, null)));
                    return;
                }
                Calendar calendar8 = Calendar.getInstance();
                int i14 = calendar8.get(1);
                int i15 = calendar8.get(2);
                int i16 = calendar8.get(5);
                calendar8.set(i14, i15, i16, 0, 0, 0);
                long timeInMillis8 = calendar8.getTimeInMillis();
                calendar8.set(i14, i15, i16 + 1, 0, 0, 0);
                arrayList.add(new fp4(timeInMillis8, calendar8.getTimeInMillis() - 1, on6.M0(2131745312, null)));
            }
        }
    }

    public static int J1(String str) {
        String[] strArr = {on6.M0(2131748771, null).toLowerCase(), on6.M0(2131750788, null).toLowerCase(), on6.M0(2131748365, null).toLowerCase(), on6.M0(2131754158, null).toLowerCase(), on6.M0(2131748344, null).toLowerCase(), on6.M0(2131748749, null).toLowerCase(), on6.M0(2131748751, null).toLowerCase(), on6.M0(2131753881, null).toLowerCase(), on6.M0(2131745163, null).toLowerCase(), on6.M0(2131747436, null).toLowerCase(), on6.M0(2131747441, null).toLowerCase(), on6.M0(2131751564, null).toLowerCase()};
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

    public final void K1(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        String m;
        ArrayList arrayList3 = this.k3;
        arrayList3.clear();
        ArrayList arrayList4 = this.j3;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) obj;
                    if (ztc.h(ztc.w0).f().id == user.id) {
                        m = on6.M0(2131745505, null);
                    } else {
                        m = gz2.m(10, user.first_name, user.last_name);
                    }
                    hp4 hp4Var = new hp4(2131232720, 4, m);
                    hp4Var.f = user;
                    arrayList4.add(hp4Var);
                } else if (obj instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj;
                    String str = chat.title;
                    if (str.length() > 12) {
                        str = str.substring(0, 10).concat("...");
                    }
                    hp4 hp4Var2 = new hp4(2131232720, 4, str);
                    hp4Var2.f = chat;
                    arrayList4.add(hp4Var2);
                }
            }
        }
        if (arrayList2 != null) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                fp4 fp4Var = (fp4) arrayList2.get(i2);
                hp4 hp4Var3 = new hp4(2131232715, 6, fp4Var.a);
                hp4Var3.g = fp4Var;
                arrayList4.add(hp4Var3);
            }
        }
        if (z) {
            arrayList4.add(new hp4(2131230998, 2131754135, null, 7));
        }
        if (getAdapter() != null) {
            n51 n51Var = new n51((byte) 5, (Object) getAdapter(), false);
            h18.a(this.n3, true).b(n51Var);
            if (!arrayList4.isEmpty() && n51Var.b) {
                this.l3.g1(0, 0);
            }
        }
    }

    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        arrayList.add(new o7c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Y6));
        arrayList.add(new o7c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Z6));
        return arrayList;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.m3) {
            canvas.drawRect(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), j6c.h0);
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
            if (S instanceof gp4) {
                ((gp4) S).updateColors();
            }
        }
        for (int i2 = 0; i2 < getAttachedScrapChildCount(); i2++) {
            View R = R(i2);
            if (R instanceof gp4) {
                ((gp4) R).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
