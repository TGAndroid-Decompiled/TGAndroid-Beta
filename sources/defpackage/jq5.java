package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;
public final class jq5 extends vq {
    public final byte e;
    public final dr5 f;

    public jq5(dr5 dr5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = dr5Var;
    }

    @Override
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        dr5 dr5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj2;
                String str2 = dr5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) dr5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            pl.z2(arrayList);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                BitmapDrawable bitmapDrawable4 = (BitmapDrawable) obj2;
                String str3 = dr5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) dr5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable3.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            pl.z2(arrayList2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                BitmapDrawable bitmapDrawable5 = (BitmapDrawable) obj;
                BitmapDrawable bitmapDrawable6 = (BitmapDrawable) obj2;
                Integer num3 = (Integer) dr5Var.a.get(str);
                boolean z = bitmapDrawable5 instanceof tm;
                if (z) {
                    dr5Var.f.remove((tm) bitmapDrawable5);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((tm) bitmapDrawable5).u();
                    }
                    if (bitmapDrawable5 instanceof l79) {
                        ((l79) bitmapDrawable5).y(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Object o(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof tm) {
                    this.f.f.add((tm) bitmapDrawable);
                }
                return (BitmapDrawable) super.o(str, bitmapDrawable);
            default:
                return super.o(str, obj);
        }
    }

    @Override
    public final int t(Object obj) {
        switch (this.e) {
            case 0:
                return dr5.a0((BitmapDrawable) obj);
            case 1:
                return dr5.a0((BitmapDrawable) obj);
            default:
                return dr5.a0((BitmapDrawable) obj);
        }
    }

    public jq5(dr5 dr5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = dr5Var;
    }
}
