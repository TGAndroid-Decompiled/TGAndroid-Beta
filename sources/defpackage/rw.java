package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.l;
public final class rw extends View implements bhe {
    public final kp5 a;
    public final my b;
    public kx c;
    public kx d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public iy n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public rw(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.s = nm.M(18.0f);
        this.w = nm.M(10.0f);
        this.a = kp5Var;
        this.b = myVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.o0(nm.M(6.0f));
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (this.n != null) {
            if (this.f) {
                this.h.g(canvas);
            }
            canvas.save();
            canvas.translate(this.s, nm.M(10.0f));
            kx kxVar = this.c;
            kp5 kp5Var = this.a;
            int i2 = 0;
            if (kxVar != null) {
                l.s(kp5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            float f = 0.0f;
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                l.s(kp5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                my myVar = this.b;
                if (myVar == null || !myVar.K) {
                    f = nm.M(17.0f);
                }
                float f2 = f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (myVar != null && myVar.K) {
                    i2 = nm.M(17.0f);
                }
                canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, l.w1);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        kx kxVar = this.c;
        my myVar = this.b;
        kp5 kp5Var = this.a;
        if (kxVar != null && (g2 = l.g(kp5Var, myVar, kxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null && (g = l.g(kp5Var, myVar, kxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) ki6.M0(2131754853, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        TLRPC.Photo photo;
        ImageReceiver imageReceiver;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        String str;
        Layout.Alignment alignment;
        int M;
        int size = View.MeasureSpec.getSize(i);
        iy iyVar = this.n;
        if (iyVar.b != iyVar.a.articles.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        iy iyVar2 = this.n;
        phc phcVar = iyVar2.a.articles.get(iyVar2.b);
        int M2 = nm.M(fna.V0 - 16);
        long j = phcVar.photo_id;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        my myVar = this.b;
        if (i8 != 0) {
            if (myVar != null) {
                photo = ly.f(myVar.I, j);
            } else {
                photo = ly.d(j, this.r);
            }
        } else {
            photo = null;
        }
        ImageReceiver imageReceiver2 = this.h;
        if (photo != null) {
            this.f = true;
            TLRPC.PhotoSize y = og4.y(photo.sizes, nm.b1(false), false, null, false);
            TLRPC.PhotoSize y2 = og4.y(photo.sizes, 80, true, null, false);
            if (y == y2) {
                y2 = null;
            }
            imageReceiver2.X(yt5.i(y, photo), "64_64", yt5.i(y2, photo), "64_64_b", null, y.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M3 = nm.M(60.0f);
        int M4 = size - nm.M(36.0f);
        if (this.f) {
            float M5 = nm.M(44.0f);
            imageReceiver.g0((size - M) - nm.M(8.0f), nm.M(8.0f), M5, M5);
            M4 = (int) (M4 - (imageReceiver.Q0 + nm.M(6.0f)));
        }
        int M6 = nm.M(18.0f);
        String str2 = phcVar.title;
        if (str2 != null) {
            i4 = M4;
            i5 = 1;
            i3 = M3;
            f = 6.0f;
            this.c = l.n(this.a, this, str2, null, i4, this.w, this.n, Layout.Alignment.ALIGN_NORMAL, 3, this.b);
        } else {
            i3 = M3;
            i4 = M4;
            i5 = 1;
            f = 6.0f;
        }
        kx kxVar = this.c;
        int i9 = this.s;
        int i10 = this.w;
        if (kxVar != null) {
            int lineCount = kxVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = g59.v(f, this.c.d.getHeight(), M2);
            M6 = this.c.d.getHeight() + M6;
            int i11 = 0;
            while (true) {
                if (i11 < lineCount) {
                    if (this.c.d.getLineLeft(i11) != 0.0f) {
                        i7 = i5;
                        break;
                    }
                    i11++;
                } else {
                    i7 = 0;
                    break;
                }
            }
            kx kxVar2 = this.c;
            kxVar2.s = i9;
            kxVar2.w = i10;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i12 = i6;
        if (phcVar.published_date != 0 && !TextUtils.isEmpty(phcVar.author)) {
            String format = ki6.D0().h0().format(phcVar.published_date * 1000);
            String str3 = phcVar.author;
            Object[] objArr = new Object[2];
            objArr[0] = format;
            objArr[i5] = str3;
            str = ki6.a0(null, null, 2131753993, objArr);
        } else if (!TextUtils.isEmpty(phcVar.author)) {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = phcVar.author;
            str = ki6.a0(null, null, 2131754009, objArr2);
        } else if (phcVar.published_date != 0) {
            str = ki6.D0().h0().format(phcVar.published_date * 1000);
        } else if (!TextUtils.isEmpty(phcVar.description)) {
            str = phcVar.description;
        } else {
            str = phcVar.url;
        }
        int i13 = this.x + i10;
        String str4 = str;
        iy iyVar3 = this.n;
        if ((myVar != null && myVar.K) || i7 != 0) {
            alignment = t8b.a();
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        kx n = l.n(this.a, this, str4, null, i4, i13, iyVar3, alignment, i12, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M6;
            if (this.c != null) {
                height = g59.v(f, M2, height);
            }
            M6 = height;
            kx kxVar3 = this.d;
            kxVar3.s = i9;
            kxVar3.w = i10 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M6) + (this.e ? 1 : 0));
    }
}
