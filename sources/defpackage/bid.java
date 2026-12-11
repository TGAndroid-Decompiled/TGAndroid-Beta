package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class bid extends Fragment implements x86 {
    public static final WeakHashMap b = new WeakHashMap();
    public final gm8 a = new gm8();

    @Override
    public final void a(String str, t86 t86Var) {
        this.a.a(str, t86Var);
    }

    @Override
    public final t86 b(Class cls, String str) {
        return (t86) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (t86 t86Var : ((Map) this.a.b).values()) {
            t86Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (t86 t86Var : ((Map) this.a.b).values()) {
            t86Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        gm8 gm8Var = this.a;
        gm8Var.a = (byte) 5;
        for (t86 t86Var : ((Map) gm8Var.b).values()) {
            t86Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gm8 gm8Var = this.a;
        gm8Var.a = (byte) 3;
        for (t86 t86Var : ((Map) gm8Var.b).values()) {
            t86Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        gm8 gm8Var = this.a;
        gm8Var.a = (byte) 2;
        for (t86 t86Var : ((Map) gm8Var.b).values()) {
            t86Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        gm8 gm8Var = this.a;
        gm8Var.a = (byte) 4;
        for (t86 t86Var : ((Map) gm8Var.b).values()) {
            t86Var.onStop();
        }
    }
}
