package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class vfd extends Fragment implements e76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final vj8 a = new vj8();

    @Override
    public final void a(String str, a76 a76Var) {
        this.a.a(str, a76Var);
    }

    @Override
    public final a76 b(Class cls, String str) {
        return (a76) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (a76 a76Var : ((Map) this.a.b).values()) {
            a76Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (a76 a76Var : ((Map) this.a.b).values()) {
            a76Var.onActivityResult(i, i2, intent);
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
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 5;
        for (a76 a76Var : ((Map) vj8Var.b).values()) {
            a76Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 3;
        for (a76 a76Var : ((Map) vj8Var.b).values()) {
            a76Var.onResume();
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
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 2;
        for (a76 a76Var : ((Map) vj8Var.b).values()) {
            a76Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 4;
        for (a76 a76Var : ((Map) vj8Var.b).values()) {
            a76Var.onStop();
        }
    }
}
