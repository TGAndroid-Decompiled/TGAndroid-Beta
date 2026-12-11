package defpackage;

import android.content.pm.ShortcutManager;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class sma implements ud, rkc, exb, fxb, tsa, OnFailureListener, zkc, Vector.TLDeserializer {
    public final byte a;

    public static ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class d() {
        return ShortcutManager.class;
    }

    public static String h() {
        return Build.SOC_MODEL;
    }

    public static void i(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void k(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void l(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void c(int i, View view) {
        ((n5b) view).setColor(i);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 24:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final int e(View view) {
        return ((n5b) view).y;
    }

    @Override
    public final float f(RecyclerView recyclerView) {
        return vsa.j(recyclerView);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 9:
                if (num.intValue() == 0) {
                    return jh6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return jh6.M0(2131748532, null);
                    }
                    return jh6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView j(View view) {
        return ((q7b) view).a;
    }

    @Override
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 1:
                return;
            case 2:
                ceVar.dismiss();
                return;
            case 3:
                ceVar.dismiss();
                return;
            case 4:
                ceVar.dismiss();
                return;
            case 11:
                d3b.d2(new tfc(6, null));
                return;
            default:
                ceVar.dismiss();
                return;
        }
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        gp9.d(recyclerView);
    }

    public sma(byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void m(ce ceVar, int i) {
    }
}
