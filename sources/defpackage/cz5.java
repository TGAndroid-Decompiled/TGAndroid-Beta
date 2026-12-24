package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;
public final class cz5 extends js {
    public final byte e;
    public final wz5 f;

    public cz5(wz5 wz5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = wz5Var;
    }

    @Override
    public final void i(Object obj, Object obj2, String str) {
        byte b = this.e;
        wz5 wz5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj2;
                String str2 = wz5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) wz5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            cn.B2(arrayList);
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
                String str3 = wz5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) wz5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable3.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            cn.B2(arrayList2);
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
                Integer num3 = (Integer) wz5Var.a.get(str);
                boolean z = bitmapDrawable5 instanceof ho;
                if (z) {
                    wz5Var.f.remove((ho) bitmapDrawable5);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((ho) bitmapDrawable5).u();
                    }
                    if (bitmapDrawable5 instanceof vj9) {
                        ((vj9) bitmapDrawable5).y(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Object p(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof ho) {
                    this.f.f.add((ho) bitmapDrawable);
                }
                return (BitmapDrawable) super.p(str, bitmapDrawable);
            default:
                return super.p(str, obj);
        }
    }

    @Override
    public final int v(Object obj) {
        switch (this.e) {
            case 0:
                return wz5.a0((BitmapDrawable) obj);
            case 1:
                return wz5.a0((BitmapDrawable) obj);
            default:
                return wz5.a0((BitmapDrawable) obj);
        }
    }

    public cz5(wz5 wz5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = wz5Var;
    }
}
