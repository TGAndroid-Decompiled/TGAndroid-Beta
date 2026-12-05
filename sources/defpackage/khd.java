package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class khd extends Fragment implements n76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final cl8 a = new cl8();

    @Override
    public final void a(String str, j76 j76Var) {
        this.a.a(str, j76Var);
    }

    @Override
    public final j76 b(Class cls, String str) {
        return (j76) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (j76 j76Var : ((Map) this.a.b).values()) {
            j76Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (j76 j76Var : ((Map) this.a.b).values()) {
            j76Var.onActivityResult(i, i2, intent);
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
        cl8 cl8Var = this.a;
        cl8Var.a = (byte) 5;
        for (j76 j76Var : ((Map) cl8Var.b).values()) {
            j76Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        cl8 cl8Var = this.a;
        cl8Var.a = (byte) 3;
        for (j76 j76Var : ((Map) cl8Var.b).values()) {
            j76Var.onResume();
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
        cl8 cl8Var = this.a;
        cl8Var.a = (byte) 2;
        for (j76 j76Var : ((Map) cl8Var.b).values()) {
            j76Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        cl8 cl8Var = this.a;
        cl8Var.a = (byte) 4;
        for (j76 j76Var : ((Map) cl8Var.b).values()) {
            j76Var.onStop();
        }
    }
}
